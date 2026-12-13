package com.supportai.controller;

import com.supportai.dto.AdminDashboardResponse;
import com.supportai.dto.AgentRecommendationResponse;
import com.supportai.dto.DateRangeAnalyticsResponse;
import com.supportai.dto.HistoricalAnalyticsResponse;
import com.supportai.dto.RoleUpdateRequest;
import com.supportai.dto.SlaAnalyticsResponse;
import com.supportai.dto.SlaReportResponse;
import com.supportai.dto.TicketAssignmentRequest;
import com.supportai.dto.TicketClassificationUpdateRequest;
import com.supportai.dto.TicketResponse;
import com.supportai.dto.UserResponse;
import com.supportai.entity.TicketCategory;
import com.supportai.entity.TicketPriority;
import com.supportai.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import com.supportai.dto.AgentRecommendationResponse;
import com.supportai.service.AgentAssignmentRecommendationService;
import com.supportai.service.SlaAnalyticsService;
import com.supportai.service.SlaBackfillService;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.supportai.service.AdminDashboardService;
import com.supportai.service.TicketService;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final TicketService ticketService;
    
    private final AdminDashboardService adminDashboardService;
    private final SlaAnalyticsService slaAnalyticsService;
    
    private final AgentAssignmentRecommendationService
    agentAssignmentRecommendationService;
    
    private final SlaBackfillService slaBackfillService;
    

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/users/{id}/role")
    public ResponseEntity<UserResponse> updateUserRole(
            @PathVariable Long id,
            @Valid @RequestBody RoleUpdateRequest request) {

        UserResponse response =
                userService.updateUserRole(
                        id,
                        request.getRole());

        return ResponseEntity.ok(response);
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/tickets/{ticketId}/assign")
    public ResponseEntity<TicketResponse> assignTicket(
            @PathVariable Long ticketId,
            @Valid @RequestBody TicketAssignmentRequest request) {

        TicketResponse response =
                ticketService.assignTicket(
                        ticketId,
                        request.getAgentId(),
                        request.getAssignedByEmail()
                        );

        return ResponseEntity.ok(response);
    }
    
    @PatchMapping("/tickets/{ticketId}/classification")
    @PreAuthorize("hasRole('ADMIN')")
    public TicketResponse updateTicketClassification(
            @PathVariable Long ticketId,
            @Valid @RequestBody TicketClassificationUpdateRequest request,
            Authentication authentication) {

        return ticketService.updateTicketClassification(
                ticketId,
                request,
                authentication.getName()
        );
    }
    
    @GetMapping("/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public AdminDashboardResponse getDashboard() {

        return adminDashboardService.getDashboard();
    }
    
    
    @GetMapping("/dashboard/analytics")
    @PreAuthorize("hasRole('ADMIN')")
    public DateRangeAnalyticsResponse getDateRangeAnalytics(
            @RequestParam LocalDate from,
            @RequestParam LocalDate to) {

        return adminDashboardService.getDateRangeAnalytics(
                from,
                to
        );
    }
    
    @GetMapping("/dashboard/historical-analytics")
    @PreAuthorize("hasRole('ADMIN')")
    public HistoricalAnalyticsResponse getHistoricalAnalytics(
            @RequestParam LocalDate from,
            @RequestParam LocalDate to) {

        return adminDashboardService.getHistoricalAnalytics(
                from,
                to
        );
    }
    
    @GetMapping("/tickets/{ticketId}/assignment-recommendation")
    @PreAuthorize("hasRole('ADMIN')")
    public List<AgentRecommendationResponse> recommendAgent(
            @PathVariable Long ticketId) {

        return agentAssignmentRecommendationService
                .recommendAgent(ticketId);
    }
    
    @PostMapping("/tickets/{ticketId}/auto-assign")
    @PreAuthorize("hasRole('ADMIN')")
    public TicketResponse autoAssignTicket(
            @PathVariable Long ticketId,
            Authentication authentication) {

        return agentAssignmentRecommendationService
                .autoAssignTicket(
                        ticketId,
                        authentication.getName()
                );
    }
    
    @GetMapping("/dashboard/sla-analytics")
    @PreAuthorize("hasRole('ADMIN')")
    public SlaAnalyticsResponse getSlaAnalytics() {

        return slaAnalyticsService.getSlaAnalytics();
    }
    
    
    @PostMapping("/dashboard/sla-backfill")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> backfillSlaDeadlines() {

        int updated =
                slaBackfillService.backfillSlaDeadlines();

        return Map.of(
                "message", "SLA deadlines backfilled successfully",
                "updatedTickets", updated
        );
    }
    
    @GetMapping("/dashboard/sla-report")
    @PreAuthorize("hasRole('ADMIN')")
    public SlaReportResponse getSlaReport(

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate from,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate to,

            @RequestParam(required = false)
            TicketPriority priority,

            @RequestParam(required = false)
            TicketCategory category,

            @RequestParam(required = false)
            String slaStatus,

            @RequestParam(required = false)
            Boolean escalated) {

        return slaAnalyticsService.getSlaReport(
                from,
                to,
                priority,
                category,
                slaStatus,
                escalated
        );
    }
    
    
    
}