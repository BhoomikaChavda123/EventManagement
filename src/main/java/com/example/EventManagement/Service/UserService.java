package com.example.EventManagement.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.EventManagement.Model.User;
import com.example.EventManagement.Model.User.Role;
import com.example.EventManagement.Repo.UsersRepo;

@Service
public class UserService {

	
	  @Autowired
	public UsersRepo usersRepo;

	    @Autowired
	    private PasswordEncoder passwordEncoder; 
	    
	    
	    
	    public User registerUser(String username, String password, String email, String role) {
	        User user = new User();
	        user.setUsername(username);
	        user.setPassword(passwordEncoder.encode(password));
	        user.setEmail(email);
	        user.setRole(Role.valueOf(role)); 
	        user.setEnabled(true);
	        return usersRepo.save(user);
	    }  
	    
	    public List<User> alluser()
	    {
	    	return usersRepo.findAll();
	    }
	

	  
}	

