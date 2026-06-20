package com.example.productservice.dto.productServiceDTOs;


import com.example.productservice.model.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateProductResponseDTO {

    private ProductDTO productDTO;


    public static CreateProductResponseDTO fromProduct(Product product)
    {
        CreateProductResponseDTO responseDTO = new CreateProductResponseDTO();
        responseDTO.setProductDTO(ProductDTO.fromProduct(product));
        return responseDTO;
    }

}
