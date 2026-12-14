package com.supportai.dto;

import com.supportai.enums.NotificationType;

//import com.supportai.entity.NotificationType;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class NotificationPreferenceResponse {

    private NotificationType notificationType;
    private boolean enabled;
}