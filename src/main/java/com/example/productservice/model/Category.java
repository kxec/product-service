package com.example.productservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Category extends BaseModel {

    private String name;

    @OneToMany
    private List<Product> featuredProducts;

    @OneToMany(mappedBy = "category")
    private List<Product> products;

    private String description;

}
