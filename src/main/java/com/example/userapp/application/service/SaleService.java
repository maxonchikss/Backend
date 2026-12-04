package com.example.userapp.application.service;

import com.example.userapp.domain.repository.SaleRepository;
import com.example.userapp.model.Sale;
import com.github.javafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class SaleService {

    @Autowired
    private SaleRepository saleRepository;

    private final Faker faker = new Faker();
    private final String[] artists = {"Captain Hollywood Project", "Haddaway", "Aqua", "Snap!", "Sandra", "Masterboy", "Magic Affair", "E-Type", "La Bouche", "2 Unlimited"};
    private final String[] albums = {"More and More", "What Is Love", "Aquarium", "The Power", "Maria Magdalena", "Feel the Heat", "Omen III", "Set the World on Fire", "Sweet Dreams", "No Limit"};

    public List<Sale> generateAndSave() {
        List<Sale> sales = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (int i = 0; i < 60; i++) {
            LocalDate date = today.minusDays(faker.number().numberBetween(1, 180));
            String artist = artists[faker.number().numberBetween(0, artists.length)];
            String album = albums[faker.number().numberBetween(0, albums.length)];
            double price = 20.0 + faker.number().randomDouble(2, 5, 20);
            int count = faker.number().numberBetween(1, 100);
            sales.add(new Sale(date, artist, album, price, count));
        }
        saleRepository.saveAll(sales);
        return sales;
    }

    public List<Sale> getAll() {
        return saleRepository.findAll();
    }
}