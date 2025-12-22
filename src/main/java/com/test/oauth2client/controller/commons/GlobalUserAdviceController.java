package com.test.oauth2client.controller.commons;

import java.util.Iterator;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalUserAdviceController {
	
	@ModelAttribute("loginUsername")
    public String loginUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth != null ? auth.getName() : null;
    }

    @ModelAttribute("loginRole")
    public String loginRole() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return null;

        Iterator<? extends GrantedAuthority> it = auth.getAuthorities().iterator();
        return it.hasNext() ? it.next().getAuthority() : null;
    }

}
