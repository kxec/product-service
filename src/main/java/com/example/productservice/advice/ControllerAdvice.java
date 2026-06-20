package com.example.productservice.advice;

import com.example.productservice.dto.errorDTOs.ErrorResponseDTO;
import com.example.productservice.exception.ProductNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerAdvice {

    @ExceptionHandler(ProductNotFoundException.class)
    public ErrorResponseDTO handleProductNotFound(ProductNotFoundException ex)
    {
        ErrorResponseDTO response = new ErrorResponseDTO();
        response.setMessage(ex.getMessage());
        return response;
    }

}
