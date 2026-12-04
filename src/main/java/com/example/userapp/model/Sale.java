package com.example.userapp.model;

import java.time.LocalDate;

public class Sale {
    private Integer id;
    private LocalDate saleDate;
    private String artist;
    private String album;
    private Double price;
    private Integer salesCount;

    public Sale() {}

    public Sale(LocalDate saleDate, String artist, String album, Double price, Integer salesCount) {
        this.saleDate = saleDate;
        this.artist = artist;
        this.album = album;
        this.price = price;
        this.salesCount = salesCount;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public LocalDate getSaleDate() { return saleDate; }
    public void setSaleDate(LocalDate saleDate) { this.saleDate = saleDate; }

    public String getArtist() { return artist; }
    public void setArtist(String artist) { this.artist = artist; }

    public String getAlbum() { return album; }
    public void setAlbum(String album) { this.album = album; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Integer getSalesCount() { return salesCount; }
    public void setSalesCount(Integer salesCount) { this.salesCount = salesCount; }
}

//docker compose down -v
//docker compose up --build -d
//curl -X GET http://localhost:8080/api/stats/line -o line_chart.png
//curl -X GET http://localhost:8080/api/stats/bar -o bar_chart.png
//curl -X GET http://localhost:8080/api/stats/pie -o pie_chart.png
//./mvnw clean package -DskipTests
//http://localhost:8080/statistics.html