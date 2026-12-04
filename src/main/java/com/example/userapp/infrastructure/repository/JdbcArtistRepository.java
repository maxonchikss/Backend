package com.example.userapp.infrastructure.repository;

import com.example.userapp.domain.repository.ArtistRepository;
import com.example.userapp.model.Artist;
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
public class JdbcArtistRepository implements ArtistRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Artist> findAll() {
        return jdbcTemplate.query(
                "SELECT id, name, country FROM artists",
                (rs, rowNum) -> {
                    Artist a = new Artist();
                    a.setId(rs.getInt("id"));
                    a.setName(rs.getString("name"));
                    a.setCountry(rs.getString("country"));
                    return a;
                }
        );
    }

    @Override
    public Optional<Artist> findById(Integer id) {
        List<Artist> list = jdbcTemplate.query(
                "SELECT id, name, country FROM artists WHERE id = ?",
                (rs, rowNum) -> {
                    Artist a = new Artist();
                    a.setId(rs.getInt("id"));
                    a.setName(rs.getString("name"));
                    a.setCountry(rs.getString("country"));
                    return a;
                },
                id
        );
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    @Override
    public Artist save(Artist artist) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO artists (name, country) VALUES (?, ?)",
                    Statement.RETURN_GENERATED_KEYS
            );
            ps.setString(1, artist.getName());
            ps.setString(2, artist.getCountry());
            return ps;
        }, keyHolder);
        artist.setId(keyHolder.getKey().intValue());
        return artist;
    }

    @Override
    public Artist update(Artist artist) {
        jdbcTemplate.update(
                "UPDATE artists SET name = ?, country = ? WHERE id = ?",
                artist.getName(), artist.getCountry(), artist.getId()
        );
        return artist;
    }

    @Override
    public void deleteById(Integer id) {
        jdbcTemplate.update("DELETE FROM artists WHERE id = ?", id);
    }
}