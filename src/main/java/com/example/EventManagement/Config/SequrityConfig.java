package com.example.EventManagement.Config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.EventManagement.Service.UserDetailsServiceImpl;

@Configuration 
@EnableWebSecurity
public class SequrityConfig {  
	
	@Autowired
	private UserDetailsServiceImpl userDetailsService;

	    @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }    
	   
	    @Bean
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	        http
	            .csrf(csrf -> csrf.disable())
	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers("/register", "/login").permitAll()
	                .requestMatchers(HttpMethod.GET, "/events/all").hasRole("ADMIN")
	                .requestMatchers(HttpMethod.POST, "/events").hasAnyRole("ADMIN", "ORGANIZER")
	                .requestMatchers(HttpMethod.PUT, "/events/**").hasAnyRole("ADMIN", "ORGANIZER")
	                .requestMatchers(HttpMethod.DELETE, "/events/**").hasRole("ADMIN")
	                .requestMatchers("/users/*/events").hasRole("USER") // FIXED LINE 
	                .requestMatchers(
	                        "/swagger-ui/**",
	                        "/swagger-ui.html",
	                        "/v3/api-docs/**",
	                        "/v3/api-docs.yaml",
	                        "/register", "/login"
	                    ).permitAll()
	                .anyRequest().authenticated()
	                
	            )
	            //.formLogin(withDefaults())
	            .httpBasic( Customizer.withDefaults())
	            .logout(logout -> logout.permitAll());
	        return http.build();
	    } 

}
