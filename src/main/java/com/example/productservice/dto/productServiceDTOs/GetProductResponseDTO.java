package com.example.productservice.dto.productServiceDTOs;

import com.example.productservice.model.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetProductResponseDTO {

    private ProductDTO productDTO;


    public static GetProductResponseDTO fromProduct(Product product)
    {
        GetProductResponseDTO responseDTO = new GetProductResponseDTO();
        responseDTO.setProductDTO(ProductDTO.fromProduct(product));
        return responseDTO;
    }
}
