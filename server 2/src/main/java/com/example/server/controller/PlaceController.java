package com.example.server.controller;
import org.springframework.web.bind.annotation.*;

import com.example.server.model.Place;
import com.example.server.services.PlaceService;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class PlaceController {

    private final PlaceService placeService;

    public PlaceController(PlaceService placeService) {
        this.placeService = placeService;
    }

    @GetMapping("/places")
    public List<Place> getAllPlace() {
        return placeService.getAllPlaces();
    }
}
