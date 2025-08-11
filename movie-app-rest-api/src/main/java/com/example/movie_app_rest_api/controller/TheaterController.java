package com.example.movie_app_rest_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.example.movie_app_rest_api.model.Theater;
import com.example.movie_app_rest_api.service.TheaterService;

@RestController
@RequestMapping("/api")
public class TheaterController {

    @Autowired
    private TheaterService theaterService;

    @GetMapping("/theaters")
    public List<Theater> getAllTheaters() {
        return theaterService.getAllTheaters();
    }

    @PostMapping("/theaters")
    public Theater createTheater(@RequestBody Theater theater) {
        return theaterService.createTheater(theater);
    }

    @GetMapping("/theaters/{id}")
    public ResponseEntity<Theater> getTheaterById(@PathVariable Long id) {
        Theater theater = theaterService.getTheaterById(id);
        return new ResponseEntity<>(theater, HttpStatus.OK);
    }

    @PutMapping("/theaters/{id}")
    public Theater updateTheater(@RequestBody Theater theater, @PathVariable Long id) {
        Theater existing = theaterService.getTheaterById(id);
        existing.setName(theater.getName());
        existing.setLocation(theater.getLocation());
        return theaterService.createTheater(existing);
    }

    @DeleteMapping("/theaters/{id}")
    public String deleteTheater(@PathVariable Long id) {
        theaterService.deleteTheater(id);
        return "Theater deleted with ID " + id;
    }
}
