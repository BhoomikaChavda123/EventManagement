package com.example.EventManagement.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.EventManagement.Model.Event;
import com.example.EventManagement.Repo.EventRepo;

@Service
public class EventService {
   
	@Autowired
	EventRepo ev; 

	
	public Event addevent(Event even)
	{
		return ev.save(even);
	} 
	
	public String bookevent(Long id)
	{ 
		Optional<Event> event=ev.findById(id);
		if(event.isPresent()) {
		 return "available";
		} 
		return "not avialable";
	} 
	
	 public List<Event> viewevent() {
	        return ev.findAll(); 
	    }
	
	 public Optional<Event> viewid(Long id)
	 {
		 return ev.findById(id);
	 } 
	 
	

	 @Transactional
	 public Event updateevent(Event event, Long id) {
	     Optional<Event> existOpt = ev.findById(id);
	     if (existOpt.isPresent()) {
	         Event exist = existOpt.get();
	         exist.setTitle(event.getTitle());
	         exist.setDescription(event.getDescription());
	         exist.setLocation(event.getLocation());
	         exist.setStartTime(event.getStartTime());
	         exist.setEndTime(event.getEndTime());
	         exist.setActive(event.isActive());
	         
	         return ev.save(exist);
	     } else {
	         throw new RuntimeException("Event not found with id: " + id);
	     }
	 }

	 
	 @Transactional
	 public String deleteevent(Long id) {
	     if (ev.existsById(id)) { 
	         ev.deleteById(id);
	         return "Event deleted successfully";
	     } else {
	         return "Event not found";
	     }
	 }
}
