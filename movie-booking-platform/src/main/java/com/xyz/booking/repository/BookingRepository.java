package com.xyz.booking.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.xyz.booking.domain.Booking;
public interface BookingRepository extends JpaRepository<Booking,Long>{}
