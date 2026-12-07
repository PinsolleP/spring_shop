package com.example.demo.model;

import com.example.demo.utils.TableRow;
import jakarta.persistence.*;

import java.io.Serializable;

/**
 * Represents an article in the shop.
 *
 * This entity stores the article's information and its associated category.
 * It also provides the data required to display articles in a table.
 */
@Entity
public class Article implements Serializable, TableRow {
    private static final long serialVersionUID = 1L;
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String brand;
    private double price;

    @ManyToOne
    private Category category;

    /**
     * Default constructor required by JPA.
     */
    public Article() {}

    /**
     * Creates a new article with the specified information.
     *
     * @param name the article's name
     * @param brand the article's brand
     * @param price the article's price
     * @param category the category associated with the article
     */
    public Article(String name, String brand, double price, Category category){
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.category = category;
    }

    /**
     * Returns the article's identifier.
     *
     * @return the article's ID
     */
    public long getId() {
        return id;
    }

    /**
     * Returns the article's name.
     *
     * @return the article's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the article's brand.
     *
     * @return the article's brand
     */
    public String getBrand() {
        return brand;
    }

    /**
     * Returns the article's price.
     *
     * @return the article's price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Updates the article's name.
     *
     * @param name the new article name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Updates the article's brand.
     *
     * @param brand the new article brand
     */
    public void setBrand(String brand) {
        this.brand = brand;
    }

    /**
     * Updates the article's price.
     *
     * @param price the new article price
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Updates the category associated with the article.
     *
     * @param category the new category
     */
    public void setCategory(Category category) {
        this.category = category;
    }

    /**
     * Returns a string representation of the article.
     *
     * @return a string containing the article's information
     */
    @Override
    public String toString() {
        return "Article{" +
                "name='" + name + '\'' +
                ", brand='" + brand + '\'' +
                ", price=" + price +
                '}';
    }

    /**
     * Returns the column names used to display articles in a table.
     *
     * @return an array containing the column names
     */
    @Override
    public String[] getColumnNames() {
        return new String[]{"ID", "Nom", "Marque", "Prix"};
    }

    /**
     * Returns the article's data as an array of strings for table display.
     *
     * @return an array containing the article's ID, name, brand and price
     */
    @Override
    public String[] getRowData() {
        return new String[]{
                String.valueOf(id),
                name,
                brand,
                String.valueOf(price)
        };
    }
}
