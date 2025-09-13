package com.example.EventManagement.Service;
import com.example.EventManagement.Exception.BookingNotAllowedException;
import com.example.EventManagement.Exception.EventNotFoundException;
import com.example.EventManagement.Model.Event;
import com.example.EventManagement.Model.EventBooking;
import com.example.EventManagement.Model.User;
import com.example.EventManagement.Repo.EventBookingRepo;
import com.example.EventManagement.Repo.EventRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class EventBookingService {

    @Autowired
    private EventBookingRepo bookingRepo;

    @Autowired
    private EventRepo eventRepo;


    public String bookEvent(User user, Long eventId) {
        Event event = eventRepo.findById(eventId)
            .orElseThrow(() -> new EventNotFoundException("Event not found with id: " + eventId));

        if (!event.isActive()) {
            throw new BookingNotAllowedException("This event is not available for booking.");
        }
        boolean alreadyBooked = bookingRepo.existsByUserAndEvent(user, event);
        if (alreadyBooked) {
            throw new BookingNotAllowedException("You have already booked this event.");
        }

        EventBooking booking = new EventBooking();
        booking.setUser(user);
        booking.setEvent(event);
        bookingRepo.save(booking);

        return "Event booked successfully!";
    }
}