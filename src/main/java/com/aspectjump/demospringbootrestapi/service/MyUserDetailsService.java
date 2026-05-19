package com.aspectjump.demospringbootrestapi.service;

import java.util.ArrayList;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service  
public class MyUserDetailsService implements UserDetailsService {  

    @Override  
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {  
        // In a real application, you would fetch the user from the database.  
        if ("foo".equals(username)) {  
            //return new User("foo", "$2a$10$DowJonesFunnelGwenStacy.DecryptedPassword", new ArrayList<>());  
        	return new User("foo", "$2a$12$N8imPHCs8hUCkWfh8ji1IO0dX9NU9YtK8WPY.2NbbHb.nOaYltUb.", new ArrayList<>());
            // The password here should be encoded using BCrypt or any other encoding strategy  
        } else {  
            throw new UsernameNotFoundException("User not found");  
        }  
    }  
}  
