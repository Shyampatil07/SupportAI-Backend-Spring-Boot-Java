package com.supportai.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AgentRecommendationResponse {

    private Long agentId;
    private String agentName;

    private long activeTickets;
    private long openTickets;
    private long inProgressTickets;

    private long categoryResolvedTickets;

    private double workloadScore;
    private double priorityScore;
    private double expertiseScore;

    private double totalScore;

    private String reason;
}