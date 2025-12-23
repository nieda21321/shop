package com.test.jwtest.service.impl;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.test.jwtest.dto.UserDTO;
import com.test.jwtest.mapper.UserMapper;
import com.test.jwtest.service.UserService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService{

	private final UserMapper userMapper;
	private final BCryptPasswordEncoder bCryptPasswordEncoder;

	@Override
	public boolean userInfoValidate(UserDTO userDTO) {

		String username = userDTO.getUsername();
		boolean userInfoValidate = false;
		
		int userChkCnt = userMapper.userInfoValidate(username);
		
		if ( userChkCnt > 0) {
			
			log.info("중복 사용자 오류");
		} else {
			
			userInfoValidate = true;
		}
		
		return userInfoValidate;
	}

	@Override
	public boolean insertUser(UserDTO userDTO) {
		
		 // 중복 검증 실패 
	    if (!userInfoValidate(userDTO)) {
	     
	    	log.info("중복 검증 실패");
	        throw new IllegalArgumentException("이미 사용 중인 아이디입니다.");
	    }
	    
	    log.info("중복 검증 성공");
	    
	    String password = userDTO.getPassword();
		String encdPassword = bCryptPasswordEncoder.encode(password);
		
		UserDTO insertUserDTO = new UserDTO();
		insertUserDTO.setUsername(userDTO.getUsername());
		insertUserDTO.setPassword(encdPassword);
		insertUserDTO.setRole("ROLE_ADMIN");
		
		boolean inserted = userMapper.insertUser(insertUserDTO);
		
		if (!inserted) {
			
		   log.info("사용자 등록 불가 서버 오류확인요청");
		   throw new RuntimeException("서버 오류로 인해 사용자 등록 실패");
	    }

		log.info("사용자 등록 정상 처리 완료");
		return true;
	}

}
