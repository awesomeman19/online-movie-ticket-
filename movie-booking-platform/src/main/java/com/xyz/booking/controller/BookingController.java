package com.xyz.booking.controller;
import org.springframework.web.bind.annotation.*;
import com.xyz.booking.service.BookingService;
import com.xyz.booking.dto.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
 private final BookingService service;
 public BookingController(BookingService s){this.service=s;}

 @PostMapping
 public BookingResponse book(@RequestBody BookingRequest req){
   return service.book(req);
 }
}
