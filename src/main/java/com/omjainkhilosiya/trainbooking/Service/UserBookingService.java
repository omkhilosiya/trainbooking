package com.omjainkhilosiya.trainbooking.Service;

import com.omjainkhilosiya.trainbooking.Entity.Ticket;
import com.omjainkhilosiya.trainbooking.Entity.User;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserBookingService {

    private final Map<String, Ticket> bookings = new ConcurrentHashMap<>();
    private final Map<String, User> users = new ConcurrentHashMap<>();

    public Ticket bookTicket(Ticket ticket) {
        if (ticket.getTicketId() == null || ticket.getTicketId().isEmpty()) {
            ticket.setTicketId(UUID.randomUUID().toString());
        }
        bookings.put(ticket.getTicketId(), ticket);

        // attach to user
        if (ticket.getUserId() != null) {
            users.computeIfAbsent(ticket.getUserId(), id -> new User("", "", "", new ArrayList<>(), id));
            User u = users.get(ticket.getUserId());
            if (u.getTicketsBooked() == null) u.setTicketsBooked(new ArrayList<>());
            u.getTicketsBooked().add(ticket);
        }

        return ticket;
    }

    public boolean cancelBooking(String bookingId) {
        Ticket t = bookings.remove(bookingId);
        if (t == null) return false;
        if (t.getUserId() != null) {
            User u = users.get(t.getUserId());
            if (u != null && u.getTicketsBooked() != null) {
                u.getTicketsBooked().removeIf(x -> bookingId.equals(x.getTicketId()));
            }
        }
        return true;
    }

    public List<Ticket> getBookingsByUser(String userId) {
        User u = users.get(userId);
        if (u == null) return Collections.emptyList();
        return u.getTicketsBooked() == null ? Collections.emptyList() : new ArrayList<>(u.getTicketsBooked());
    }
}
