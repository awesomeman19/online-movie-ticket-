package com.xyz.booking.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.xyz.booking.domain.Show;
public interface ShowRepository extends JpaRepository<Show,Long>{}
