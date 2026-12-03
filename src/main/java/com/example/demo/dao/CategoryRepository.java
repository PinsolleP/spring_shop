package com.example.demo.dao;

import com.example.demo.model.Article;
import com.example.demo.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    public List<Category> findByName(String name);

    boolean existsByName(String newName);
}
