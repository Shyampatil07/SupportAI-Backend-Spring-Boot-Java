package com.supportai.service;

import com.supportai.dto.NotificationPreferenceResponse;
import com.supportai.dto.NotificationPreferenceUpdateRequest;
import com.supportai.entity.NotificationPreference;
import com.supportai.enums.NotificationType;

import java.util.List;

public interface NotificationPreferenceService {
	List<NotificationPreferenceResponse> getMyPreferences(
	        String userEmail
	);
	
	NotificationPreferenceResponse updatePreference(
	        String userEmail,
	        NotificationType notificationType,
	        NotificationPreferenceUpdateRequest request
	);
	
}