package com.test.oauth2client.dto;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.core.user.OAuth2User;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CustomOAuth2User implements OAuth2User{
	
	// 로그인인증서버(네이버, 구글,...)에서 받아오는 정보들
	private final Map<String, Object> attributes;

	// OAuth2 서비스 서버이름을 구분하기 위한 필드
	private final String from; 
	
	@Override
	public Map<String, Object> getAttributes() {

		return this.attributes;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		
		Collection<GrantedAuthority> roleList = new ArrayList<>();
		roleList.add(new GrantedAuthority() {
		
			@Override
			public String getAuthority() {
				
				//if(from.equals("")) return "ROLE_USER";
				return CustomOAuth2User.this.from;
			}
		});
		return roleList;
	}

	@Override
	public String getName() { // attributes속성중에 유니크한값을 사용 - email or mobile
		
		return (String)((Map<String, Object>)this.attributes.get("response")).get("mobile"); // get("email")
	}
}
