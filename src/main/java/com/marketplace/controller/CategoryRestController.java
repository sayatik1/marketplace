package com.marketplace.controller;


import com.marketplace.dto.category.CategoryRequestDto;
import com.marketplace.dto.category.CategoryResponseDto;
import com.marketplace.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryRestController {

    private final CategoryService categoryService;

    public CategoryRestController(CategoryService categoryService){
        this.categoryService = categoryService;
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER','SELLER','ADMIN')")
    public CategoryResponseDto getCategory(@PathVariable Long id){
        return categoryService.getCategoryById(id);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('USER','SELLER','ADMIN')")
    public List<CategoryResponseDto> getCategories(){
        return categoryService.getCategories();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponseDto creatCategory(@RequestBody CategoryRequestDto category){

        return categoryService.createCategory(category);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public CategoryResponseDto updateCategory(@PathVariable Long id,
                                              @RequestBody CategoryRequestDto dto){
        return categoryService.updateCategory(id, dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable Long id){

        categoryService.deleteCategory(id);
    }
}
