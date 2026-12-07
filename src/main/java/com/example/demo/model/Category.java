package com.example.demo.model;

import com.example.demo.utils.TableRow;
import jakarta.persistence.*;

import java.util.Collection;

/**
 * Represents a category in the shop.
 *
 * A category can contain multiple articles.
 * This entity also provides the data required to display categories in a table.
 */
@Entity
public class Category implements TableRow {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;

    @OneToMany(mappedBy = "category")
    private Collection<Article> articles;

    /**
     * Default constructor required by JPA.
     */
    public Category() {
    }

    /**
     * Creates a new category with the specified name.
     *
     * @param name the category's name
     */
    public Category(String name) {
        this.name = name;
    }

    /**
     * Returns the category's identifier.
     *
     * @return the category's ID
     */
    public long getId() {
        return id;
    }

    /**
     * Returns the category's name.
     *
     * @return the category's name
     */
    public String getName() {
        return name;
    }

    /**
     * Updates the category's name.
     *
     * @param name the new category name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns a string representation of the category.
     *
     * @return a string containing the category's ID and name
     */
    @Override
    public String toString() {
        return "Category{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    /**
     * Returns the column names used to display categories in a table.
     *
     * @return an array containing the column names
     */
    @Override
    public String[] getColumnNames() {
        return new String[]{"ID", "Nom"};
    }

    /**
     * Returns the category's data as an array of strings for table display.
     *
     * @return an array containing the category's ID and name
     */
    @Override
    public String[] getRowData() {
        return new String[]{
                String.valueOf(id),
                name
        };
    }
}
