package com.marketplace.service;

import com.marketplace.dto.CategoryRequestDto;
import com.marketplace.dto.CategoryResponseDto;
import com.marketplace.entity.Category;
import org.springframework.stereotype.Service;

import java.util.List;


public interface CategoryService {

    CategoryResponseDto createCategory(CategoryRequestDto dto);
    List<CategoryResponseDto> getCategories();
    CategoryResponseDto getCategoryById(Long id);
    CategoryResponseDto updateCategory(Long id, CategoryRequestDto dto);
    void deleteCategory(Long id);

}
