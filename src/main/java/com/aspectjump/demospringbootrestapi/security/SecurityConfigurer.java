package com.aspectjump.demospringbootrestapi.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.aspectjump.demospringbootrestapi.filter.JwtRequestAuthenticationFilter;
import com.aspectjump.demospringbootrestapi.service.MyUserDetailsService;  

@Configuration  
@EnableWebSecurity  
public class SecurityConfigurer extends WebSecurityConfigurerAdapter {  

    @Autowired  
    private MyUserDetailsService myUserDetailsService;  
    
    @Autowired  
    private JwtRequestAuthenticationFilter jwtRequestFilter;  

    @Override  
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {  
        auth.userDetailsService(myUserDetailsService);  
    }  

    @Bean  
    public PasswordEncoder passwordEncoder() {  
        return new BCryptPasswordEncoder();  
    }  

    @Override  
    @Bean  
    public AuthenticationManager authenticationManagerBean() throws Exception {  
        return super.authenticationManagerBean();  
    }  

    @Override  
    protected void configure(HttpSecurity http) throws Exception {  
        http.csrf().disable()  
                .authorizeRequests()  
                .antMatchers("/authenticate").permitAll() // Allow access to the authenticate endpoint without authentication  
                .anyRequest().authenticated() // All other requests need to be authenticated  
                .and()  
                .sessionManagement()  
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS); // Ensure we use stateless session (no session is created)  

        http.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class); // Add our custom JWT filter  
    }  
}  
