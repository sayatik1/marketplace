package com.marketplace.service;

import com.marketplace.dto.category.CategoryRequestDto;
import com.marketplace.dto.category.CategoryResponseDto;

import java.util.List;


public interface CategoryService {

    CategoryResponseDto createCategory(CategoryRequestDto dto);
    List<CategoryResponseDto> getCategories();
    CategoryResponseDto getCategoryById(Long id);
    CategoryResponseDto updateCategory(Long id, CategoryRequestDto dto);
    void deleteCategory(Long id);

}
