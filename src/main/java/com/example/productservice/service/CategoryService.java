package com.example.productservice.service;

import com.example.productservice.repository.CategoryRepository;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {

    private CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    public void deleteCategory(Long id)
    {
        categoryRepository.deleteById(id);
    }


}
