package com.supportai.controller;

import com.supportai.dto.NotificationPreferenceResponse;
import com.supportai.dto.NotificationPreferenceUpdateRequest;
import com.supportai.entity.NotificationPreference;
import com.supportai.enums.NotificationType;
import com.supportai.service.NotificationPreferenceService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notification-preferences")
@RequiredArgsConstructor
public class NotificationPreferenceController {

    private final NotificationPreferenceService
            notificationPreferenceService;

    @GetMapping
    public List<NotificationPreferenceResponse> getMyPreferences(
            Authentication authentication) {

        return notificationPreferenceService
                .getMyPreferences(
                        authentication.getName()
                );
    }
    
    @PatchMapping("/{type}")
    public NotificationPreferenceResponse updatePreference(
            @PathVariable NotificationType type,
            @Valid @RequestBody NotificationPreferenceUpdateRequest request,
            Authentication authentication) {

        return notificationPreferenceService.updatePreference(
                authentication.getName(),
                type,
                request
        );
    }
    
}