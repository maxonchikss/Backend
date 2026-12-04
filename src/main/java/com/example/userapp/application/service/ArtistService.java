package com.example.userapp.application.service;

import com.example.userapp.domain.repository.ArtistRepository;
import com.example.userapp.model.Artist;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistService {

    @Autowired
    private ArtistRepository artistRepository;

    public List<Artist> getAll() {
        return artistRepository.findAll();
    }

    public Artist getById(Integer id) {
        return artistRepository.findById(id).orElse(null);
    }

    public Artist create(Artist artist) {
        return artistRepository.save(artist);
    }

    public Artist update(Artist artist) {
        return artistRepository.update(artist);
    }

    public void delete(Integer id) {
        artistRepository.deleteById(id);
    }
}