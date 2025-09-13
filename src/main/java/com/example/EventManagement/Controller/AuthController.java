package com.example.EventManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.EventManagement.Model.User;
import com.example.EventManagement.Service.UserService;

@RestController
public class AuthController {
    
	@Autowired
    private UserService userService; 
	
	

	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody User user) {
	    // Check for existing username
	    if (userService.usersRepo.findByUsername(user.getUsername()) != null) {
	        return ResponseEntity.badRequest().body("Username already exists");
	    }

	    // Use the service to register
	    userService.registerUser(
	        user.getUsername(),
	        user.getPassword(),
	        user.getEmail(),
	        user.getRole() != null ? user.getRole().name() : "ROLE_USER"
	    );
	    return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
	} 
	
	@GetMapping("/events/all")
	public List<User> all()
	{
		return userService.alluser();
	}

}
