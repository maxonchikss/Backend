package com.example.userapp.presentation.controller;

import com.example.userapp.application.service.ArtistService;
import com.example.userapp.model.Artist;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artists")
public class ArtistRestController {

    @Autowired
    private ArtistService artistService;

    @GetMapping
    public List<Artist> getAll() {
        return artistService.getAll();
    }

    @GetMapping("/{id}")
    public Artist getById(@PathVariable Integer id) {
        return artistService.getById(id);
    }

    @PostMapping
    public Artist create(@RequestBody Artist artist) {
        return artistService.create(artist);
    }

    @PutMapping("/{id}")
    public Artist update(@PathVariable Integer id, @RequestBody Artist artist) {
        artist.setId(id);
        return artistService.update(artist);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        artistService.delete(id);
        return "Artist with id " + id + " deleted";
    }
}