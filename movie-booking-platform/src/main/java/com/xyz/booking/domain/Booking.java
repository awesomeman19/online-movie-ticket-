package com.xyz.booking.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="bookings")
public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 private Long showId;
 private int seatCount;
 private BigDecimal totalPrice;

 public Long getId(){return id;}
 public Long getShowId(){return showId;}
 public void setShowId(Long s){this.showId=s;}
 public int getSeatCount(){return seatCount;}
 public void setSeatCount(int c){this.seatCount=c;}
 public BigDecimal getTotalPrice(){return totalPrice;}
 public void setTotalPrice(BigDecimal p){this.totalPrice=p;}
}
