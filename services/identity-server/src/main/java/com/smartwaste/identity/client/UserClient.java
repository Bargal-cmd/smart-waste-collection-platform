package com.smartwaste.identity.client;


import com.smartwaste.identity.user.dto.request.ResetPasswordRequest;

public interface UserClient {
	void resetPassword(String id, ResetPasswordRequest request);

}