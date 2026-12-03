package com.example.demo.model;

import com.example.demo.utils.TableRow;
import jakarta.persistence.*;

import java.util.Collection;

@Entity
public class Category implements TableRow {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;

    @OneToMany(mappedBy = "category")
    private Collection<Article> articles;

    public Category() {
    }

    public Category(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Category{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public String[] getColumnNames() {
        return new String[]{"ID", "Nom"};
    }

    @Override
    public String[] getRowData() {
        return new String[]{
                String.valueOf(id),
                name
        };
    }
}
