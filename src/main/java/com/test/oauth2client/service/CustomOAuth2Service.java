package com.test.oauth2client.service;

import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.test.oauth2client.dto.CustomOAuth2User;

@Service
public class CustomOAuth2Service extends DefaultOAuth2UserService {
	@Override
	public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {

		// 인증서버 아이디값 디버깅
		System.out.println("OAuth2 인증서버 : " + userRequest.getClientRegistration().getRegistrationId()); // naver
		/*
		if(userRequest.getClientRegistration().getRegistrationId().equals("naver")) {
		
		} else if(userRequest.getClientRegistration().getRegistrationId().equals("google")) {
			
		} else {
			System.out.println("인증서브 오류!");
		}
		*/
		
		OAuth2User oAuth2User = super.loadUser(userRequest);
		// attributes 속성 디버깅
		System.out.println(oAuth2User.getAttributes());
		// attributes : {resultcode=00, message=success, response={id=rv232hs4ZY7V0RFmlZ37IVymZi7ph6mVSrriOAoSF5A, email=xxx, mobile=xxx, mobile_e164=xxxx, name=xxx}}
		// role : OAUTH2_USER
		
        // 인증서버가 여러개일때 DB저장시 구분하기 위한 문자열 ROLE_NAVER, ROLE_GOOGLE, ROLE_KAKAO, ....
        String from = "ROLE_" + userRequest.getClientRegistration().getRegistrationId().toUpperCase(); 
		CustomOAuth2User customOAuth2User = new CustomOAuth2User(oAuth2User.getAttributes(), from);
		// role : OAUTH2_USER
		return customOAuth2User;
	}
}
