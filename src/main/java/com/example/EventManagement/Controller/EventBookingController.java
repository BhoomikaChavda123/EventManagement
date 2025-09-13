package com.example.EventManagement.Controller;

import com.example.EventManagement.Model.User;
import com.example.EventManagement.Service.EventBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
public class EventBookingController {

    @Autowired
    private EventBookingService bookingService;

    @PostMapping("/events/{id}/book")
    public ResponseEntity<String> bookEvent(@PathVariable Long id, @AuthenticationPrincipal User user) {
        String result = bookingService.bookEvent(user, id);
        if (result.equals("Event booked successfully!")) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.badRequest().body(result);
        }
    }
}
