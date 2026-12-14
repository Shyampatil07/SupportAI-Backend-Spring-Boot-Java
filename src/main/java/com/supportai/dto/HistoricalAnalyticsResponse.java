package com.supportai.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class HistoricalAnalyticsResponse {

    private LocalDate from;

    private LocalDate to;

//    private long ticketsCreated;

    private long ticketsResolved;

    private long ticketsClosed;

    private long ticketsReopened;

    private double averageResolutionTimeHours;
}