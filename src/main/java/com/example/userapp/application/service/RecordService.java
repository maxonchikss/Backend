package com.example.userapp.application.service;

import com.example.userapp.domain.repository.RecordRepository;
import com.example.userapp.model.Record;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecordService {

    @Autowired
    private RecordRepository recordRepository;

    public List<Record> getAll() {
        return recordRepository.findAll();
    }

    public Record getById(Integer id) {
        return recordRepository.findById(id).orElse(null);
    }

    public Record create(Record record) {
        return recordRepository.save(record);
    }

    public Record update(Record record) {
        return recordRepository.update(record);
    }

    public void delete(Integer id) {
        recordRepository.deleteById(id);
    }
}