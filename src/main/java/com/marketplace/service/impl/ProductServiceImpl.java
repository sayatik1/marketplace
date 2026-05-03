package com.marketplace.service.impl;

import com.marketplace.dto.product.ProductRequestDto;
import com.marketplace.dto.product.ProductResponseDto;
import com.marketplace.entity.Category;
import com.marketplace.entity.Product;
import com.marketplace.mapper.ProductMapper;
import com.marketplace.repository.CategoryRepository;
import com.marketplace.repository.ProductRepository;
import com.marketplace.service.ProductService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductRepository productRepository,
                              CategoryRepository categoryRepository,
                              ProductMapper productMapper){
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.productMapper = productMapper;
    }



    @Override
    public ProductResponseDto createProduct(ProductRequestDto dto){

        if(dto == null){
            throw new IllegalArgumentException("Product is null");
        }

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new EntityNotFoundException("Category not found"));

        Product existing = productRepository.findByName(dto.getName());

        if(existing != null){
            return productMapper.toDto(existing);
        }

        Product entity = productMapper.toEntity(dto);
        entity.setCategory(category);

        return productMapper.toDto(productRepository.save(entity));
    }

    @Override
    public List<ProductResponseDto> getProducts(){
        return productMapper.toDtoList(productRepository.findAll());
    }

    @Override
    public ProductResponseDto getProductById(Long id){

        return productMapper.toDto(productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found")));
    }

    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto dto){
        Product entity = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new EntityNotFoundException("Category not found"));

        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        entity.setCategory(category);

        Product updated = productRepository.save(entity);

        return productMapper.toDto(updated);
    }

    @Override
    public void deleteProduct(Long id){
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category not found"));
        productRepository.delete(product);
    }


}
