package com.example.productservice.service;

import com.example.productservice.exception.ProductNotFoundException;
import com.example.productservice.model.Category;
import com.example.productservice.model.Product;
import com.example.productservice.repository.CategoryRepository;
import com.example.productservice.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

public class DBProductService implements ProductService{

    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public DBProductService(ProductRepository productRepository , CategoryRepository categoryRepository)
    {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Product createProduct(Product product) {
       Category toBeSetCategory = getCategory(product.getCategory().getName());
       product.setCategory(toBeSetCategory);
       return productRepository.save(product);
    }

    @Override
    public Product getProduct(Long id) {

        Optional<Product> productWrapper = productRepository.findById(id);

        if(productWrapper.isEmpty())
        {
            throw new ProductNotFoundException("Sorry the Product Requested is not available");
        }

        return productWrapper.get();
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }

    @Override
    public Product replaceProduct(Product product) {

        boolean isPresent = productRepository.existsById(product.getId());

        if(isPresent)
        {
          Category toBesetCategory = getCategory(product.getCategory().getName());
          product.setCategory(toBesetCategory);
         return productRepository.save(product);
        }

        throw new ProductNotFoundException("Sorry the Product you are trying to update is not available");
    }


    public Product partialUpdateProduct(Product product)
    {

        Optional<Product> productWrapper= productRepository.findById(product.getId());

        if(productWrapper.isEmpty())
        {
            throw new ProductNotFoundException("Sorry the Product you are trying to update is not available");
        }

        Product productFromRepo = productWrapper.get();

        if(product.getTitle() != null)
        {
            productFromRepo.setTitle(product.getTitle());
        }

        if(product.getPrice() != null)
        {
            productFromRepo.setPrice(product.getPrice());
        }

        if(product.getDescription() != null)
        {
            productFromRepo.setDescription(product.getDescription());
        }

        if(product.getCategory() != null)
        {
            Category toBeSetCategory = getCategory(product.getCategory().getName());
            product.setCategory(toBeSetCategory);
            productFromRepo.setCategory(product.getCategory());
        }

        return productRepository.save(productFromRepo);
    }

    private Category getCategory(String name)
    {
        Optional<Category> categoryWrapper = categoryRepository.findByName(name);

        if(categoryWrapper.isEmpty())
        {
            Category category = new Category();
            category.setName(name);
            return categoryRepository.save(category);
        }

        return categoryWrapper.get();
    }


}
