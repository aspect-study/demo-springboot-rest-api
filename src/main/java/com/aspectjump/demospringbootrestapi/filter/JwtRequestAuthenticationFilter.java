package com.aspectjump.demospringbootrestapi.filter;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.aspectjump.demospringbootrestapi.service.MyUserDetailsService;

@Component
public class JwtRequestAuthenticationFilter extends OncePerRequestFilter {

	@Autowired  
    private MyUserDetailsService myUserDetailsService;  

    @Autowired  
    //private JwtUtil jwtUtil;  

    @Override  
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)  
            throws ServletException, IOException {  

        final String authorizationHeader = request.getHeader(HttpHeaders.AUTHORIZATION);  

        String username = null;  
        String jwt = null;  

        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {  
            jwt = authorizationHeader.substring(7);  
            try {  
                //username = jwtUtil.extractUsername(jwt);  
            } catch (Exception e) {  
                // In a real application, better logging should be performed here.  
            }  
        }  

        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {  

            UserDetails userDetails = this.myUserDetailsService.loadUserByUsername(username);  

//            if (jwtUtil.validateToken(jwt, userDetails)) {  
//
//                UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =   
//                    new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());  
//                usernamePasswordAuthenticationToken  
//                        .setDetails(new WebAuthenticationDetailsSource().buildDetails(request));  
//                SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);  
//            }  
        }  
        chain.doFilter(request, response);  
    }  
}
