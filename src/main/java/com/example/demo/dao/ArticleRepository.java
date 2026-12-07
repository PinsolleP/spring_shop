package com.example.demo.dao;

import com.example.demo.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Repository interface for managing Article entities.
 *
 * Provides CRUD operations and custom queries to retrieve articles
 * from the database based on different criteria.
 */
public interface ArticleRepository extends JpaRepository<Article, Long> {

    /**
     * Finds articles matching the specified brand.
     *
     * @param brand the brand to search for
     * @return a list of articles matching the brand
     */
    public List<Article> findByBrand(String brand);

    /**
     * Finds articles whose brand contains the specified text.
     *
     * @param brand the text to search for in the brand
     * @return a list of matching articles
     */
    public List<Article> findByBrandContaining(String brand);

    /**
     * Finds articles matching the specified brand and price.
     *
     * @param brand the brand to search for
     * @param price the exact price to match
     * @return a list of matching articles
     */
    public List<Article> findByBrandAndPrice(String brand, double price);

    /**
     * Finds articles matching the specified brand and having a price
     * greater than the given amount.
     *
     * @param brand the brand to search for
     * @param price the minimum price threshold
     * @return a list of matching articles
     */
    public List<Article> findByBrandAndPriceGreaterThan(String brand, double price);

    /**
     * Searches for articles whose brand contains the specified text
     * and whose price is greater than the given amount.
     *
     * @param brand the text to search for in the brand
     * @param price the minimum price threshold
     * @return a list of matching articles
     */
    @Query("select A from Article A where A.brand like %:brand% and A.price > :price")
    public List<Article> searchArticles(@Param("brand") String brand, @Param("price") double price);

    /**
     * Finds articles matching the specified name and brand.
     *
     * @param name the article's name
     * @param brand the article's brand
     * @return a list of matching articles
     */
    public List<Article> findByNameAndBrand(String name, String brand);

    /**
     * Checks whether at least one article belongs to the specified category.
     *
     * @param categoryId the category's identifier
     * @return true if an article exists in the category, false otherwise
     */
    boolean existsByCategory_Id(Long categoryId);
}
