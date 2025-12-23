package com.test.jwtest.service;

import com.test.jwtest.dto.UserDTO;

public interface UserService {
	
	boolean userInfoValidate(UserDTO userDTO);
	
	boolean insertUser(UserDTO userDTO);
}
