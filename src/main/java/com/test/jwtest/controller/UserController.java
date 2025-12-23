package com.test.jwtest.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.jwtest.dto.UserDTO;
import com.test.jwtest.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
public class UserController {
	
	private final UserService userService;

    @PostMapping("/addUser")
    public String addUser(UserDTO userDTO) {
        
    	userService.insertUser(userDTO);
        
    	return "회원가입성공";
    }
}
