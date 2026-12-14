package com.supportai.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.supportai.dto.NotificationCreateRequest;
import com.supportai.dto.NotificationResponse;
import com.supportai.entity.Notification;
import com.supportai.entity.NotificationPreference;
import com.supportai.entity.User;
import com.supportai.enums.NotificationType;
import com.supportai.exception.ResourceNotFoundException;
import com.supportai.repository.NotificationPreferenceRepository;
import com.supportai.repository.NotificationRepository;
import com.supportai.repository.UserRepository;
import com.supportai.service.NotificationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl
        implements NotificationService {

    private final NotificationRepository notificationRepository;

    private final UserRepository userRepository;
    
    private final NotificationPreferenceRepository
    notificationPreferenceRepository;
    
    
    @Override
    @Transactional
    public void markAllAsRead(String userEmail) {

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"
                        )
                );

        List<Notification> notifications =
                notificationRepository
                        .findByUserIdAndIsReadFalseOrderByCreatedAtDesc(
                                user.getId()
                        );

        LocalDateTime now = LocalDateTime.now();

        for (Notification notification : notifications) {
            notification.setRead(true);
            notification.setReadAt(now);
        }

        notificationRepository.saveAll(notifications);
    }
    
    
    @Override
    @Transactional
    public NotificationResponse markAsRead(
            Long notificationId,
            String userEmail) {

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"
                        )
                );

        Notification notification =
                notificationRepository.findById(notificationId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Notification not found"
                                )
                        );

        if (!notification.getUser().getId()
                .equals(user.getId())) {

            throw new AccessDeniedException(
                    "You are not allowed to access this notification"
            );
        }

        if (!notification.isRead()) {

            notification.setRead(true);
            notification.setReadAt(LocalDateTime.now());

            notificationRepository.save(notification);
        }

        return mapToResponse(notification);
    }
    
    @Override
    @Transactional
    public void createNotification(
            Long userId,
            String title,
            String message,
            NotificationType type) {

        
        
        NotificationPreference preference =
                notificationPreferenceRepository
                        .findByUserIdAndNotificationType(
                                userId,
                                type
                        )
                        .orElse(null);

        if (preference != null && !preference.isEnabled()) {
            return;
        }
        
User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + userId
                        )
                );

        Notification notification =
                Notification.builder()
                        .user(user)
                        .title(title)
                        .message(message)
                        .type(type)
                        .build();

        notificationRepository.save(notification);
    }

    @Override
    @Transactional
    public NotificationResponse createNotification(
            NotificationCreateRequest request) {

        User user = userRepository.findById(
                request.getUserId()
        ).orElseThrow(() ->
                new ResourceNotFoundException(
                        "User not found with id: "
                                + request.getUserId()
                )
        );

        Notification notification =
                Notification.builder()
                        .user(user)
                        .title(request.getTitle())
                        .message(request.getMessage())
                        .type(request.getType())
                        .build();

        Notification saved =
                notificationRepository.save(notification);

        return mapToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NotificationResponse> getMyNotifications(
            String userEmail,
            Pageable pageable) {

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"
                        )
                );

        return notificationRepository
                .findByUserIdOrderByCreatedAtDesc(
                        user.getId(),
                        pageable
                )
                .map(this::mapToResponse);
    }
    
    
    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getMyUnreadNotifications(
            String userEmail) {

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"
                        )
                );

        return notificationRepository
                .findByUserIdAndIsReadFalseOrderByCreatedAtDesc(
                        user.getId()
                )
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public long getUnreadCount(
            String userEmail) {

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"
                        )
                );

        return notificationRepository
                .countByUserIdAndIsReadFalse(user.getId());
    }

    private NotificationResponse mapToResponse(
            Notification notification) {

        return NotificationResponse.builder()
                .id(notification.getId())
                .userId(notification.getUser().getId())
                .title(notification.getTitle())
                .message(notification.getMessage())
                .type(notification.getType())
                .read(notification.isRead())
                .readAt(notification.getReadAt())
                .createdAt(notification.getCreatedAt())
                .build();
    }
}