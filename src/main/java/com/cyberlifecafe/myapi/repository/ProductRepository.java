package com.cyberlifecafe.myapi.repository;

import com.cyberlifecafe.myapi.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Product> findAll() {
        String sql = "SELECT * FROM product";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Product.class));
    }

    public Product findById(Long id) {
        String sql = "SELECT * FROM product WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Product.class), id);
    }

    public int save(Product product) {
        String sql = "INSERT INTO product (name, brand, price) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql, product.getName(), product.getBrand(), product.getPrice());
    }

    public int update(Long id, Product product) {
        String sql = "UPDATE product SET name = ?, brand = ?, price = ? WHERE id = ?";
        return jdbcTemplate.update(sql, product.getName(), product.getBrand(), product.getPrice(), id);
    }

    public int delete(Long id) {
        String sql = "DELETE FROM product WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
