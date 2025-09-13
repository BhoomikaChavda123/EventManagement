package com.example.EventManagement.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.EventManagement.Model.User;

@Repository
public interface UsersRepo extends JpaRepository<User, Long> {
	  User findByUsername(String username);

	    // Optionally, find by email if you want to support email-based login
	    User findByEmail(String email);
}

