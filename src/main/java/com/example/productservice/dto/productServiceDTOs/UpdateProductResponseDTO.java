package com.example.productservice.dto.productServiceDTOs;

import com.example.productservice.model.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateProductResponseDTO {

    private ProductDTO productDTO;

    public static UpdateProductResponseDTO fromProduct(Product product)
    {
        UpdateProductResponseDTO responseDTO = new UpdateProductResponseDTO();
        responseDTO.setProductDTO(ProductDTO.fromProduct(product));
        return  responseDTO;
    }

}
