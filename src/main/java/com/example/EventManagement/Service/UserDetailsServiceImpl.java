package com.example.EventManagement.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.EventManagement.Model.User;
import com.example.EventManagement.Repo.UsersRepo;

@Service
public class UserDetailsServiceImpl implements UserDetailsService { 
	
	
	 @Autowired
	    private UsersRepo usersRepo;

	 @Override
	    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	        User user = usersRepo.findByUsername(username);
	        if (user == null) {
	            throw new UsernameNotFoundException("User not found with username: " + username);
	        }
	        return user;
	    }

}
