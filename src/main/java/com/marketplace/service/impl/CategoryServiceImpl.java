package com.marketplace.service.impl;

import com.marketplace.dto.category.CategoryRequestDto;
import com.marketplace.dto.category.CategoryResponseDto;
import com.marketplace.entity.Category;
import com.marketplace.mapper.CategoryMapper;
import com.marketplace.repository.CategoryRepository;
import com.marketplace.service.CategoryService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository,
                               CategoryMapper categoryMapper){
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;

    }

    @Override
    public CategoryResponseDto createCategory(CategoryRequestDto dto){

        if(categoryRepository.findCategoryByName(dto.getName()) != null){
            throw new IllegalArgumentException("Category already exists");
        }
        Category category = new Category();
        category.setName(dto.getName());

        if(dto.getParentId() != null){
            Category parent = categoryRepository.findById(dto.getParentId())
                    .orElseThrow(() -> new EntityNotFoundException("Parent category not found"));

            category.setParent(parent);
        }
        categoryRepository.save(category);

        return categoryMapper.toDto(category);

    }

    @Override
    public List<CategoryResponseDto> getCategories(){
        List<Category> rootCategories = categoryRepository.findAllByParentIsNull();
        return categoryMapper.toDtoList(rootCategories);
    }

    @Override
    public CategoryResponseDto getCategoryById(Long id){
        return categoryMapper.toDto(categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Not found category by id = " + id)));
    }

    @Override
    public void deleteCategory(Long id){
        Category category = categoryRepository.findById(id).orElseThrow();
        if (!category.getChildren().isEmpty()) {
            throw new IllegalStateException("You cannot delete a category that has subcategories!");
        }
        categoryRepository.delete(category);
    }

    @Override
    public CategoryResponseDto updateCategory(Long id, CategoryRequestDto dto){
        Category entity = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Not found category by id = " + id));

        entity.setName(dto.getName());

        if (dto.getParentId() != null) {
            if (dto.getParentId().equals(id)) {
                throw new IllegalArgumentException("Category cannot be parent of itself");
            }

            Category parent = categoryRepository.findById(dto.getParentId())
                    .orElseThrow(() -> new EntityNotFoundException("Parent category not found"));

            entity.setParent(parent);
        } else {
            entity.setParent(null);
        }
        categoryRepository.save(entity);

        return categoryMapper.toDto(entity);
    }

}
