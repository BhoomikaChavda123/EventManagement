package com.example.EventManagement.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.EventManagement.Model.Event;
import com.example.EventManagement.Model.EventBooking;
import com.example.EventManagement.Model.User;

@Repository
public interface EventBookingRepo extends JpaRepository<EventBooking,Long> {

	boolean existsByUserAndEvent(User user, Event event);

}
