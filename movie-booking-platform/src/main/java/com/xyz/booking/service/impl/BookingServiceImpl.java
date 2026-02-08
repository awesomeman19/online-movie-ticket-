package com.xyz.booking.service.impl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.xyz.booking.service.BookingService;
import com.xyz.booking.service.PricingService;
import com.xyz.booking.repository.*;
import com.xyz.booking.domain.*;
import com.xyz.booking.dto.*;

@Service
public class BookingServiceImpl implements BookingService {

 private final ShowRepository showRepo;
 private final BookingRepository bookingRepo;
 private final PricingService pricingService;

 public BookingServiceImpl(ShowRepository s, BookingRepository b, PricingService p){
   this.showRepo=s; this.bookingRepo=b; this.pricingService=p;
 }

 @Transactional
 public BookingResponse book(BookingRequest req){
   Show show = showRepo.findById(req.showId).orElseThrow();
   var price = pricingService.calculate(show, req.seatCount);

   Booking booking = new Booking();
   booking.setShowId(show.getId());
   booking.setSeatCount(req.seatCount);
   booking.setTotalPrice(price);
   bookingRepo.save(booking);

   BookingResponse res = new BookingResponse();
   res.bookingId = booking.getId();
   res.totalPrice = price;
   return res;
 }
}
