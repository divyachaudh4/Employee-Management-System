package com.soft.service;

import com.soft.dto.*;

public interface UserService {

	 String register(RegisterRequest request);

	 String login(LoginRequest request);
	
}
