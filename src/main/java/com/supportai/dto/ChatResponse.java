package com.supportai.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ChatResponse {
	

    private Long conversationId;


    private String message;
}