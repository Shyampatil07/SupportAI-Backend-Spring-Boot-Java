package com.supportai.service.impl;

import com.supportai.dto.NotificationPreferenceResponse;
import com.supportai.dto.NotificationPreferenceUpdateRequest;
import com.supportai.entity.NotificationPreference;
//import com.supportai.entity.NotificationType;
import com.supportai.entity.User;
import com.supportai.enums.NotificationType;
import com.supportai.exception.ResourceNotFoundException;
import com.supportai.repository.NotificationPreferenceRepository;
import com.supportai.repository.UserRepository;
import com.supportai.service.NotificationPreferenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationPreferenceServiceImpl
        implements NotificationPreferenceService {

    private final NotificationPreferenceRepository
            notificationPreferenceRepository;

    private final UserRepository userRepository;
    
    
    @Override
    @Transactional
    public NotificationPreferenceResponse updatePreference(
            String userEmail,
            NotificationType notificationType,
            NotificationPreferenceUpdateRequest request) {

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"
                        )
                );

        NotificationPreference preference =
                notificationPreferenceRepository
                        .findByUserIdAndNotificationType(
                                user.getId(),
                                notificationType
                        )
                        .orElseGet(() -> {

                            NotificationPreference newPreference =
                                    NotificationPreference.builder()
                                            .user(user)
                                            .notificationType(
                                                    notificationType
                                            )
                                            .enabled(true)
                                            .build();

                            return notificationPreferenceRepository
                                    .save(newPreference);
                        });

        preference.setEnabled(request.getEnabled());

        NotificationPreference savedPreference =
                notificationPreferenceRepository.save(preference);

        return NotificationPreferenceResponse.builder()
                .notificationType(
                        savedPreference.getNotificationType()
                )
                .enabled(
                        savedPreference.isEnabled()
                )
                .build();
    }
    

    @Override
    @Transactional
    public List<NotificationPreferenceResponse> getMyPreferences(
            String userEmail) {

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"
                        )
                );

        List<NotificationPreference> preferences =
                notificationPreferenceRepository
                        .findByUserId(user.getId());

        if (preferences.isEmpty()) {

            preferences = createDefaultPreferences(user);
        }

        return preferences.stream()
                .map(preference ->
                        NotificationPreferenceResponse.builder()
                                .notificationType(
                                        preference.getNotificationType()
                                )
                                .enabled(
                                        preference.isEnabled()
                                )
                                .build()
                )
                .toList();
    }

    private List<NotificationPreference> createDefaultPreferences(
            User user) {

        List<NotificationPreference> preferences =
                new ArrayList<>();

        for (NotificationType type : NotificationType.values()) {

            NotificationPreference preference =
                    NotificationPreference.builder()
                            .user(user)
                            .notificationType(type)
                            .enabled(true)
                            .build();

            preferences.add(preference);
        }

        return notificationPreferenceRepository
                .saveAll(preferences);
    }
}