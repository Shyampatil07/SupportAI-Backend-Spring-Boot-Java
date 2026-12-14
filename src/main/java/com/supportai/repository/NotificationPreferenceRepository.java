package com.supportai.repository;

import com.supportai.entity.NotificationPreference;
import com.supportai.enums.NotificationType;

//import com.supportai.entity.NotificationType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface NotificationPreferenceRepository
        extends JpaRepository<NotificationPreference, Long> {

    Optional<NotificationPreference> findByUserIdAndNotificationType(
            Long userId,
            NotificationType notificationType
    );
    
    List<NotificationPreference> findByUserId(Long userId);
    
    
}