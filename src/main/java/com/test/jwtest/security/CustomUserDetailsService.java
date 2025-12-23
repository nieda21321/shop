package com.test.jwtest.security;


import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.test.jwtest.dto.UserDTO;
import com.test.jwtest.mapper.UserMapper;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

	private final UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    	
        UserDTO userDTO = userMapper.selectUserInfo(username);
        
        if (userDTO != null) {
        	
			//DB에서 받아온 user정보를 UserDetails에 전달하여 return하면 AutneticationManager가 검증
            return new CustomUserDetails(userDTO);
        }
        
        return null;
    }
}