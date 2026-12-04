package com.example.userapp.infrastructure.repository;

import com.example.userapp.domain.repository.PdfRepository;
import com.example.userapp.model.PdfFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class JdbcPdfRepository implements PdfRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Map<String, Object>> findAll() {
        return jdbcTemplate.queryForList("SELECT id, filename, content_type, uploaded_at FROM pdf_files");
    }

    @Override
    public Optional<PdfFile> findById(Integer id) {
        List<PdfFile> list = jdbcTemplate.query(
                "SELECT id, filename, content_type, data FROM pdf_files WHERE id = ?",
                (rs, rowNum) -> {
                    PdfFile f = new PdfFile();
                    f.setId(rs.getInt("id"));
                    f.setFilename(rs.getString("filename"));
                    f.setContentType(rs.getString("content_type"));
                    f.setData(rs.getBytes("data"));
                    return f;
                },
                id
        );
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    @Override
    public Integer save(PdfFile pdfFile) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO pdf_files (filename, content_type, data) VALUES (?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS
            );
            ps.setString(1, pdfFile.getFilename());
            ps.setString(2, pdfFile.getContentType());
            ps.setBytes(3, pdfFile.getData());
            return ps;
        }, keyHolder);
        return keyHolder.getKey().intValue();
    }
}