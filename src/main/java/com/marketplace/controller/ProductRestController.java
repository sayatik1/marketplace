package com.marketplace.controller;

import com.marketplace.dto.product.ProductRequestDto;
import com.marketplace.dto.product.ProductResponseDto;
import com.marketplace.service.ProductService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductRestController{

    private final ProductService productService;
    public ProductRestController(ProductService productService){
        this.productService = productService;
    }


    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ProductResponseDto getProduct(@PathVariable Long id){
        return productService.getProductById(id);
    }


    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<ProductResponseDto> getProducts(){
        return productService.getProducts();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SELLER','ADMIN')")
    public ProductResponseDto createProduct(@RequestBody ProductRequestDto product){
        return productService.createProduct(product);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SELLER','ADMIN')")
    public ProductResponseDto updateProduct(@PathVariable Long id,
                                 @RequestBody ProductRequestDto product){
        return productService.updateProduct(id,product);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SELLER','ADMIN')")
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }



}
