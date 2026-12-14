package com.supportai.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NotificationPreferenceUpdateRequest {

    @NotNull(message = "Enabled value is required")
    private Boolean enabled;
}