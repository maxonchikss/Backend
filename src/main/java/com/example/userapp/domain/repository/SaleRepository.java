package com.example.userapp.domain.repository;

import com.example.userapp.model.Sale;

import java.util.List;

public interface SaleRepository {
    List<Sale> findAll();
    void saveAll(List<Sale> sales);
}