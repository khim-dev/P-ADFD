package com.example.server.services;
import org.springframework.stereotype.Service;

import com.example.server.model.Place;
import com.example.server.repository.PlaceRepository;
import java.util.List;

@Service
public class PlaceService {

    private final PlaceRepository placeRepository;

    public PlaceService(PlaceRepository placeRepository) {
        this.placeRepository = placeRepository;
    }

    public List<Place> getAllPlaces() {
        return placeRepository.findAll();
    }
}
