package com.supportai.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.supportai.dto.NotificationCreateRequest;
import com.supportai.dto.NotificationResponse;
import com.supportai.service.NotificationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

//    @PostMapping
    public ResponseEntity<NotificationResponse> createNotification(
            @Valid @RequestBody NotificationCreateRequest request) {
    
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        notificationService
                                .createNotification(request)
                );
    
    }

    @GetMapping
    public Page<NotificationResponse> getMyNotifications(
            @PageableDefault(size = 10)
            Pageable pageable,
            Authentication authentication) {

        return notificationService.getMyNotifications(
                authentication.getName(),
                pageable
        );
    }

    @GetMapping("/unread")
    public List<NotificationResponse> getMyUnreadNotifications(
            Authentication authentication) {

        return notificationService
                .getMyUnreadNotifications(
                        authentication.getName()
                );
    }

    @GetMapping("/unread/count")
    public long getUnreadCount(
            Authentication authentication) {

        return notificationService.getUnreadCount(
                authentication.getName()
        );
    }
    
    @PatchMapping("/{id}/read")
    public NotificationResponse markAsRead(
            @PathVariable Long id,
            Authentication authentication) {

        return notificationService.markAsRead(
                id,
                authentication.getName()
        );
    }
    
    @PatchMapping("/read-all")
    public ResponseEntity<Void> markAllAsRead(
            Authentication authentication) {

        notificationService.markAllAsRead(
                authentication.getName()
        );

        return ResponseEntity.noContent().build();
    }
    
    
}