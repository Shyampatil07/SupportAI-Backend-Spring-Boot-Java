package com.supportai.service;

import java.util.List;

import com.supportai.dto.NotificationCreateRequest;
import com.supportai.dto.NotificationResponse;
import com.supportai.enums.NotificationType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface NotificationService {
	
void createNotification(
            Long userId,
            String title,
            String message,
            NotificationType type
    );

void markAllAsRead(String userEmail);

    NotificationResponse createNotification(
            NotificationCreateRequest request
    );

    Page<NotificationResponse> getMyNotifications(
            String userEmail,
            Pageable pageable
    );

    List<NotificationResponse> getMyUnreadNotifications(
            String userEmail
    );

    long getUnreadCount(
            String userEmail
    );
    
    NotificationResponse markAsRead(
            Long notificationId,
            String userEmail
    );
    
    
    
}