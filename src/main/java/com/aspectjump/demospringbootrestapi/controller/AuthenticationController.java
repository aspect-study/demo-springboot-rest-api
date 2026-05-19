package com.aspectjump.demospringbootrestapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.aspectjump.demospringbootrestapi.dto.AuthenticationRequest;
import com.aspectjump.demospringbootrestapi.dto.AuthenticationResponse;
import com.aspectjump.demospringbootrestapi.service.MyUserDetailsService;

@RestController  
public class AuthenticationController {  

    @Autowired  
    private AuthenticationManager authenticationManager;  

//    @Autowired  
//    private JwtUtil jwtUtil;  

    @Autowired  
    private MyUserDetailsService userDetailsService;  

    @RequestMapping(value = "/authenticate", method = RequestMethod.POST)  
    public ResponseEntity<?> createAuthenticationToken(@RequestBody AuthenticationRequest authenticationRequest) throws Exception {  

//        try {  
//            Authentication auth = authenticationManager.authenticate(  
//                    new UsernamePasswordAuthenticationToken(authenticationRequest.getUsername(), authenticationRequest.getPassword())  
//            );
//            System.out.println(auth.isAuthenticated());
//        } catch (AuthenticationException e) {  
//            throw new Exception("Incorrect username or password", e);  
//        }  

        final UserDetails userDetails = userDetailsService  
                .loadUserByUsername(authenticationRequest.getUsername());  

        //final String jwt = jwtUtil.generateToken(userDetails.getUsername());  

        return ResponseEntity.ok(new AuthenticationResponse(null));  
    }  
}  
