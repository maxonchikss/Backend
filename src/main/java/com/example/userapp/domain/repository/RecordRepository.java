package com.example.userapp.domain.repository;

import com.example.userapp.model.Record;

import java.util.List;
import java.util.Optional;

public interface RecordRepository {
    List<Record> findAll();
    Optional<Record> findById(Integer id);
    Record save(Record record);
    Record update(Record record);
    void deleteById(Integer id);
}