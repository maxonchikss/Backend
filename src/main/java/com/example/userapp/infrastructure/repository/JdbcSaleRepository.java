package com.example.userapp.infrastructure.repository;

import com.example.userapp.domain.repository.SaleRepository;
import com.example.userapp.model.Sale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcSaleRepository implements SaleRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Sale> findAll() {
        return jdbcTemplate.query(
                "SELECT id, sale_date, artist, album, price, sales_count FROM sales",
                (rs, rowNum) -> {
                    Sale s = new Sale();
                    s.setId(rs.getInt("id"));
                    s.setSaleDate(java.time.LocalDate.parse(rs.getString("sale_date")));
                    s.setArtist(rs.getString("artist"));
                    s.setAlbum(rs.getString("album"));
                    s.setPrice(rs.getDouble("price"));
                    s.setSalesCount(rs.getInt("sales_count"));
                    return s;
                }
        );
    }

    @Override
    public void saveAll(List<Sale> sales) {
        String sql = "INSERT INTO sales (sale_date, artist, album, price, sales_count) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.batchUpdate(sql, sales, sales.size(),
                (ps, sale) -> {
                    ps.setString(1, sale.getSaleDate().toString());
                    ps.setString(2, sale.getArtist());
                    ps.setString(3, sale.getAlbum());
                    ps.setDouble(4, sale.getPrice());
                    ps.setInt(5, sale.getSalesCount());
                }
        );
    }
}