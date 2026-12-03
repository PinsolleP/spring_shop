package com.example.demo.dao;

import com.example.demo.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    public List<Article> findByBrand(String brand);
    public List<Article> findByBrandContaining(String brand);
    public List<Article> findByBrandAndPrice(String brand, double price);
    public List<Article> findByBrandAndPriceGreaterThan(String brand, double price);
    @Query("select A from Article A where A.brand like %:brand% and A.price > :price")
    public List<Article> searchArticles(@Param("brand") String brand, @Param("price") double price);
    public List<Article> findByNameAndBrand(String name, String brand);

    boolean existsByCategory_Id(Long categoryId);
}
