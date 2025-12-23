package com.test.jwtest.security;

import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JWTLoginFilter extends UsernamePasswordAuthenticationFilter {
    
    // AuthenticationManager  주입
    private final AuthenticationManager authenticationManager;
    
    //JWTUtil 주입
  	private final JWTUtil jwtUtil;
    
    // 로그인 인증 시도 메서드
	@Override
	public Authentication attemptAuthentication(HttpServletRequest request, 
												HttpServletResponse response) throws org.springframework.security.core.AuthenticationException {

		// request "username"값을 추출 => request.getParameter("username")
		String username = obtainUsername(request); 
        String password = obtainPassword(request);
        System.out.println("▶▶▶▶▶"+ username + "/" + password);
        
        // 미인증 토큰 생성
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(username, password, null);
		
        //token에 담은 검증을 위한 AuthenticationManager로 전달 -> 인증위임 -> 미인증 토큰의 값을 DB값과 비교
        return authenticationManager.authenticate(authToken);
	}
	
	//로그인 성공시 실행하는 메소드 - JWT토큰 발급
	@Override
	protected void successfulAuthentication(HttpServletRequest request, 
											HttpServletResponse response, 
											FilterChain chain,
											Authentication authResult) throws IOException, ServletException {
		// TODO Auto-generated method stub
       System.out.println("로그인 성공");

       // *** 일반적으로 여기서 JWT 토큰을 생성 ***
       // 주입받은 JWTUtil과 로그인 성공 데이터값(UserDetails)을 이용하여 JWT 토큰을 생성(발급) ------
    	CustomUserDetails customUserDetails = (CustomUserDetails)authResult.getPrincipal();
        String username = customUserDetails.getUsername();
        Collection<? extends GrantedAuthority> authorities = authResult.getAuthorities();
        Iterator<? extends GrantedAuthority> iterator = authorities.iterator();
        GrantedAuthority auth = iterator.next();
        String role = auth.getAuthority();
        String token = jwtUtil.createJwt(username, role);

		// super.successfulAuthentication(request, response, chain, authResult);
        // 로그인 성공후 생성된 JWT토큰을 클라이언트에 전달
        response.addHeader("Authorization", "Bearer " + token);
	}

	//로그인 실패시 실행하는 메소드 - 인증실패 메세지 응답
    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest request, 
    											HttpServletResponse response,
    											org.springframework.security.core.AuthenticationException failed) throws IOException, ServletException {
    	// TODO Auto-generated method stub
        System.out.println("로그인 실패");
    	// super.unsuccessfulAuthentication(request, response, failed);
        response.setStatus(401);
    }

}