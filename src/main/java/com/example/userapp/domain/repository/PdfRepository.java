package com.example.userapp.domain.repository;

import com.example.userapp.model.PdfFile;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface PdfRepository {
    List<Map<String, Object>> findAll();
    Optional<PdfFile> findById(Integer id);
    Integer save(PdfFile pdfFile);
}