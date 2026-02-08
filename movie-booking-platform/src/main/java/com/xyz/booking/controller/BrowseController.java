package com.xyz.booking.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.xyz.booking.repository.ShowRepository;
import com.xyz.booking.domain.Show;

@RestController
@RequestMapping("/api/browse")
public class BrowseController {
 private final ShowRepository repo;
 public BrowseController(ShowRepository r){this.repo=r;}

 @GetMapping("/shows")
 public List<Show> shows(){
   return repo.findAll();
 }
}
