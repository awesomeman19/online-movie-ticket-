package com.xyz.booking.service.impl;
import org.springframework.stereotype.Service;
import com.xyz.booking.service.PricingService;
import com.xyz.booking.domain.Show;
import java.math.BigDecimal;

@Service
public class PricingServiceImpl implements PricingService {
 public BigDecimal calculate(Show show, int seats){
   BigDecimal total = show.getBasePrice().multiply(BigDecimal.valueOf(seats));
   if(seats>=3){
     total = total.subtract(show.getBasePrice().multiply(BigDecimal.valueOf(0.5)));
   }
   int h = show.getStartTime().getHour();
   if(h>=12 && h<17){
     total = total.multiply(BigDecimal.valueOf(0.8));
   }
   return total;
 }
}
