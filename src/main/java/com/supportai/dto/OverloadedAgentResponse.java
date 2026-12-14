package com.supportai.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class OverloadedAgentResponse {

    private Long agentId;

    private String agentName;

    private long activeTickets;

    private long openTickets;

    private long inProgressTickets;
}