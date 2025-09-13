package com.example.EventManagement.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.EventManagement.Model.Event;
import com.example.EventManagement.Model.User;
import com.example.EventManagement.Service.EventService;


@RestController
public class EventController {
 
	@Autowired 
	EventService es; 
	
	
   @GetMapping("/events")
   public List<Event> view(){
       return es.viewevent();
   } 
   
   @GetMapping("/events/{id}")
   public Optional<Event> viewbyid(@PathVariable Long id){
       return es.viewid(id);
   }
   

	@PostMapping("/events")
    public String add(@RequestBody Event even, @AuthenticationPrincipal User user)
    { 
		even.setCreatedBy(user);
		
		es.addevent(even); 
		return "Event Added Sucessfully";
    }  
	
	@GetMapping("/events/book/{id}")
	public String bookevent( @PathVariable Long id)
	{  
		return es.bookevent(id);
	}
	
	@PutMapping("/events/{id}")
	public Event update(@RequestBody Event event , @PathVariable Long id)
	{
		return es.updateevent(event, id);
	} 
	
	@DeleteMapping("/events/{id}")
	public String delete(@PathVariable Long id)
	{
		return es.deleteevent(id);
	} 
}
