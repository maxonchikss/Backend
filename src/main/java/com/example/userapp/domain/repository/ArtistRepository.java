package com.example.userapp.domain.repository;

import com.example.userapp.model.Artist;

import java.util.List;
import java.util.Optional;

public interface ArtistRepository {
    List<Artist> findAll();
    Optional<Artist> findById(Integer id);
    Artist save(Artist artist);
    Artist update(Artist artist);
    void deleteById(Integer id);
}