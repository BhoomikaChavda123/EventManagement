package com.example.EventManagement.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.EventManagement.Model.Event;

@Repository
public interface EventRepo extends JpaRepository<Event, Long> {

	Optional<Event> findById(int id);

	boolean existsById(int id);

	void deleteById(int id);
  
}
