package com.example.movie_app_rest_api.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.movie_app_rest_api.model.Theater;
import com.example.movie_app_rest_api.repository.TheaterRepository;

@Service
public class TheaterService {

    @Autowired
    private TheaterRepository theaterRepository;

    public List<Theater> getAllTheaters() {
        return theaterRepository.findAll();
    }

    public Theater getTheaterById(Long id) {
        return theaterRepository.findById(id).orElse(null);
    }

    public Theater createTheater(Theater theater) {
        return theaterRepository.save(theater);
    }

    public Theater updateTheater(Long id, Theater updatedTheater) {
        updatedTheater.setId(id);
        return theaterRepository.save(updatedTheater);
    }

    public void deleteTheater(Long id) {
        theaterRepository.deleteById(id);
    }
}
