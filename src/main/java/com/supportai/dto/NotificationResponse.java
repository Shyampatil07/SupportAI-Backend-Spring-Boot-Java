package com.supportai.dto;

import java.time.LocalDateTime;

import com.supportai.enums.NotificationType;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class NotificationResponse {

    private Long id;

    private Long userId;

    private String title;

    private String message;

    private NotificationType type;

    private boolean read;

    private LocalDateTime readAt;

    private LocalDateTime createdAt;
}