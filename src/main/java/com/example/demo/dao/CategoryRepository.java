package com.example.demo.dao;

import com.example.demo.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repository interface for managing Category entities.
 *
 * Provides CRUD operations and custom queries to retrieve categories
 * from the database.
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {

    /**
     * Finds categories matching the specified name.
     *
     * @param name the category name to search for
     * @return a list of matching categories
     */
    public List<Category> findByName(String name);

    /**
     * Checks whether a category with the specified name already exists.
     *
     * @param newName the category name to check
     * @return true if a category with this name exists, false otherwise
     */
    boolean existsByName(String newName);

    /**
     * Checks whether a category with the specified name already exists,
     * ignoring case differences.
     *
     * @param name the category name to check
     * @return true if a matching category exists, false otherwise
     */
    boolean existsByNameIgnoreCase(String name);
}
