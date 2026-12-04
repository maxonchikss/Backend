package com.example.userapp.infrastructure.repository;

import com.example.userapp.domain.repository.RecordRepository;
import com.example.userapp.model.Record;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcRecordRepository implements RecordRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Record> findAll() {
        return jdbcTemplate.query(
                "SELECT id, title, year, price, artist_id FROM records",
                (rs, rowNum) -> {
                    Record r = new Record();
                    r.setId(rs.getInt("id"));
                    r.setTitle(rs.getString("title"));
                    r.setYear(rs.getInt("year"));
                    r.setPrice(rs.getDouble("price"));
                    r.setArtistId(rs.getInt("artist_id"));
                    return r;
                }
        );
    }

    @Override
    public Optional<Record> findById(Integer id) {
        List<Record> list = jdbcTemplate.query(
                "SELECT id, title, year, price, artist_id FROM records WHERE id = ?",
                (rs, rowNum) -> {
                    Record r = new Record();
                    r.setId(rs.getInt("id"));
                    r.setTitle(rs.getString("title"));
                    r.setYear(rs.getInt("year"));
                    r.setPrice(rs.getDouble("price"));
                    r.setArtistId(rs.getInt("artist_id"));
                    return r;
                },
                id
        );
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    @Override
    public Record save(Record record) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO records (title, year, price, artist_id) VALUES (?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS
            );
            ps.setString(1, record.getTitle());
            ps.setInt(2, record.getYear());
            ps.setDouble(3, record.getPrice());
            ps.setInt(4, record.getArtistId());
            return ps;
        }, keyHolder);
        record.setId(keyHolder.getKey().intValue());
        return record;
    }

    @Override
    public Record update(Record record) {
        jdbcTemplate.update(
                "UPDATE records SET title = ?, year = ?, price = ?, artist_id = ? WHERE id = ?",
                record.getTitle(), record.getYear(), record.getPrice(), record.getArtistId(), record.getId()
        );
        return record;
    }

    @Override
    public void deleteById(Integer id) {
        jdbcTemplate.update("DELETE FROM records WHERE id = ?", id);
    }
}