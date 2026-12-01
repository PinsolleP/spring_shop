package com.example.demo.dao;

import com.example.demo.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    public List<Article> findByBrand(String brand);
    public List<Article> findByBrandContaining(String brand);
    public List<Article> findByBrandAndPrice(String brand, double price);
    public List<Article> findByBrandAndPriceGreaterThan(String brand, double price);
}
