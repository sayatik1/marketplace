package com.marketplace.service;

import com.marketplace.dto.ProductRequestDto;
import com.marketplace.dto.ProductResponseDto;
import com.marketplace.entity.Product;
import org.springframework.stereotype.Service;

import javax.print.attribute.standard.PrinterURI;
import java.util.List;


public interface ProductService {

    ProductResponseDto createProduct(ProductRequestDto product);
    List<ProductResponseDto> getProducts();
    ProductResponseDto getProductById(Long id);
    ProductResponseDto updateProduct(Long id, ProductRequestDto product);
    void deleteProduct(Long id);
}
