package com.example.productservice.dto.productServiceDTOs;

import com.example.productservice.model.Product;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class GetAllProductResponseDTO {

    private List<ProductDTO> productList;

    public static GetAllProductResponseDTO fromProductList(List<Product> products)
    {
        GetAllProductResponseDTO responseDTO = new GetAllProductResponseDTO();
        responseDTO.setProductList(new ArrayList<>());

        for(Product product : products)
        {
            responseDTO.getProductList().add(ProductDTO.fromProduct(product));
        }

        return responseDTO;
    }

}
