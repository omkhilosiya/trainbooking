//package com.omjainkhilosiya.trainbooking.Controller;
//
//import com.omjainkhilosiya.trainbooking.Entity.Ticket;
//import com.omjainkhilosiya.trainbooking.Service.UserBookingService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api")
//@CrossOrigin
//public class BookingController {
//
//    @Autowired
//    private UserBookingService bookingService;
//
//    @PostMapping("/bookings")
//    public Ticket book(@RequestBody Ticket ticket) {
//        return bookingService.bookTicket(ticket);
//    }
//
//    @DeleteMapping("/bookings/{id}")
//    public ResponseEntity<Void> cancel(@PathVariable String id) {
//        boolean ok = bookingService.cancelBooking(id);
//        return ok ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
//    }
//
//    @GetMapping("/users/{userId}/bookings")
//    public List<Ticket> getByUser(@PathVariable String userId) {
//        return bookingService.getBookingsByUser(userId);
//    }
//}
