package com.marketplace.service;

import com.marketplace.dto.product.ProductRequestDto;
import com.marketplace.dto.product.ProductResponseDto;

import java.util.List;


public interface ProductService {

    ProductResponseDto createProduct(ProductRequestDto product);
    List<ProductResponseDto> getProducts();
    ProductResponseDto getProductById(Long id);
    ProductResponseDto updateProduct(Long id, ProductRequestDto product);
    void deleteProduct(Long id);
}
