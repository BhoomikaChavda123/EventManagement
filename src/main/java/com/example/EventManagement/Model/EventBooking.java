package com.example.EventManagement.Model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "event_bookings")
public class EventBooking {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne
	    @JsonBackReference("user-bookings")
	    private User user;

	    @ManyToOne
	    @JsonBackReference("event-bookings")
	    private Event event;

	    private LocalDateTime bookedAt = LocalDateTime.now();

		public EventBooking() {
			super();
		}

		public EventBooking(User user, Event event, LocalDateTime bookedAt) {
			super();
			this.user = user;
			this.event = event;
			this.bookedAt = bookedAt;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public User getUser() {
			return user;
		}

		public void setUser(User user) {
			this.user = user;
		}

		public Event getEvent() {
			return event;
		}

		public void setEvent(Event event) {
			this.event = event;
		}

		public LocalDateTime getBookedAt() {
			return bookedAt;
		}

		public void setBookedAt(LocalDateTime bookedAt) {
			this.bookedAt = bookedAt;
		}

		@Override
		public String toString() {
			return "EventBooking [id=" + id + ", user=" + user + ", event=" + event + ", bookedAt=" + bookedAt + "]";
		}

	    
}
