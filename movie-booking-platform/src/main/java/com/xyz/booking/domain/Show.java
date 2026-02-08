package com.xyz.booking.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="shows")
public class Show {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 private String theatre;
 private String movie;
 private LocalDateTime startTime;
 private BigDecimal basePrice;
 @Version
 private Long version;

 public Long getId(){return id;}
 public String getTheatre(){return theatre;}
 public void setTheatre(String t){this.theatre=t;}
 public String getMovie(){return movie;}
 public void setMovie(String m){this.movie=m;}
 public LocalDateTime getStartTime(){return startTime;}
 public void setStartTime(LocalDateTime s){this.startTime=s;}
 public BigDecimal getBasePrice(){return basePrice;}
 public void setBasePrice(BigDecimal p){this.basePrice=p;}
}
