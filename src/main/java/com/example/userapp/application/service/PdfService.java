package com.example.userapp.application.service;

import com.example.userapp.domain.repository.PdfRepository;
import com.example.userapp.model.PdfFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
public class PdfService {

    @Autowired
    private PdfRepository pdfRepository;

    public List<Map<String, Object>> getAll() {
        return pdfRepository.findAll();
    }

    public Integer upload(MultipartFile file) throws IOException {
        PdfFile pdfFile = new PdfFile();
        pdfFile.setFilename(file.getOriginalFilename());
        pdfFile.setContentType(file.getContentType());
        pdfFile.setData(file.getBytes());
        return pdfRepository.save(pdfFile);
    }

    public PdfFile getById(Integer id) {
        return pdfRepository.findById(id).orElse(null);
    }
}