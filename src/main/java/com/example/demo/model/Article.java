package com.example.demo.model;

import com.example.demo.utils.TableRow;
import jakarta.persistence.*;

import java.io.Serializable;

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


    public Article() {}


    public Article(String name, String brand, double price, Category category){
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.category = category;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Article{" +
                "name='" + name + '\'' +
                ", brand='" + brand + '\'' +
                ", price=" + price +
                '}';
    }

    @Override
    public String[] getColumnNames() {
        return new String[]{"ID", "Nom", "Marque", "Prix"};
    }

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
