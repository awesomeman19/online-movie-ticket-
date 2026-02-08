package com.xyz.booking.service;
import com.xyz.booking.domain.Show;
import java.math.BigDecimal;
public interface PricingService {
 BigDecimal calculate(Show show, int seats);
}
