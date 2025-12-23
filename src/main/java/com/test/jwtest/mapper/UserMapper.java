package com.test.jwtest.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.test.jwtest.dto.UserDTO;

@Mapper
public interface UserMapper {

	// 사용자 체크
	UserDTO selectUserInfo(String username);
	
	// 사용자 검증 체크
	Integer userInfoValidate(String username);
	
	// 회원가입
	boolean insertUser(UserDTO userDTO);
}
