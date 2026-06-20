package com.example.productservice.dto.productServiceDTOs;

import com.example.productservice.model.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateProductRequestDTO {

    private ProductDTO productDTO;

    public Product toProduct()
    {
        return this.getProductDTO().toProduct();
    }
}
