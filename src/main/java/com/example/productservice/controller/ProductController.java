package com.example.productservice.controller;

import com.example.productservice.dto.productServiceDTOs.*;
import com.example.productservice.model.Product;
import com.example.productservice.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService)
    {
        this.productService = productService;
    }


    @PostMapping("")
    public CreateProductResponseDTO createProduct(@RequestBody CreateProductRequestDTO requestDTO)
    {
        Product product = productService.createProduct(requestDTO.toProduct());
        return CreateProductResponseDTO.fromProduct(product);

    }

    @GetMapping("/{id}")
    public GetProductResponseDTO getProduct(@PathVariable Long id)
    {
        Product product = productService.getProduct(id);
        return GetProductResponseDTO.fromProduct(product);
    }

    @GetMapping("")
    public GetAllProductResponseDTO getAllProducts()
    {
        List<Product> products = productService.getAllProducts();
        return GetAllProductResponseDTO.fromProductList(products);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id)
    {
        productService.deleteProduct(id);
    }

    @PutMapping("/replace")
    public UpdateProductResponseDTO replaceProduct(@RequestBody UpdateProductRequestDTO requestDTO)
    {
        Product product = productService.replaceProduct(requestDTO.toProduct());
        return UpdateProductResponseDTO.fromProduct(product);
    }

    @PatchMapping("/update")
    public UpdateProductResponseDTO partialUpdate(@RequestBody UpdateProductRequestDTO requestDTO)
    {
            Product product = productService.partialUpdateProduct(requestDTO.toProduct());
            return UpdateProductResponseDTO.fromProduct(product);
    }
}
