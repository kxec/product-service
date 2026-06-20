package com.example.productservice.dto.productServiceDTOs;

import com.example.productservice.model.Category;
import com.example.productservice.model.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDTO {

    private Long id;
    private String title;
    private Double price;
    private String description;
    private String categoryName;

    public static ProductDTO fromProduct(Product product)
    {
        ProductDTO responseDTO = new ProductDTO();
        responseDTO.setId(product.getId());
        responseDTO.setPrice(product.getPrice());
        responseDTO.setTitle(product.getTitle());
        responseDTO.setCategoryName(product.getCategory().getName());
        responseDTO.setDescription(product.getDescription());

        return responseDTO;
    }

    public Product toProduct()
    {
        Product product = new Product();

        product.setId(this.getId());
        product.setTitle(this.getTitle());
        product.setPrice(this.getPrice());
        product.setDescription(this.getDescription());
        Category category = new Category();
        category.setName(this.getCategoryName());
        product.setCategory(category);
        return product;
    }

}
