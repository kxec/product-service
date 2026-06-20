package com.example.productservice.config;
import com.example.productservice.repository.CategoryRepository;
import com.example.productservice.repository.ProductRepository;
import com.example.productservice.service.DBProductService;
import com.example.productservice.service.ProductService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductServiceConfiguration {

    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public ProductServiceConfiguration(ProductRepository productRepository , CategoryRepository categoryRepository)
    {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Bean
    public ProductService initProductService(@Value("${product.service.type}") String type)
    {
        if(type.equals("dbservice"))
            return new DBProductService(productRepository , categoryRepository);

        return null;
    }


}
