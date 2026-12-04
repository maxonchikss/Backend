package com.example.userapp.presentation.controller;

import com.example.userapp.application.service.RecordService;
import com.example.userapp.model.Record;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
public class RecordRestController {

    @Autowired
    private RecordService recordService;

    @GetMapping
    public List<Record> getAll() {
        return recordService.getAll();
    }

    @GetMapping("/{id}")
    public Record getById(@PathVariable Integer id) {
        return recordService.getById(id);
    }

    @PostMapping
    public Record create(@RequestBody Record record) {
        return recordService.create(record);
    }

    @PutMapping("/{id}")
    public Record update(@PathVariable Integer id, @RequestBody Record record) {
        record.setId(id);
        return recordService.update(record);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        recordService.delete(id);
        return "Record with id " + id + " deleted";
    }
}