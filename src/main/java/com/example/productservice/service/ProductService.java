package com.example.productservice.service;

import com.example.productservice.model.Product;

import java.util.List;

public interface ProductService {

    Product createProduct(Product product);
    Product getProduct(Long id);
    List<Product> getAllProducts();
    void deleteProduct(Long id);
    Product replaceProduct(Product product);
    Product partialUpdateProduct(Product product);

}
