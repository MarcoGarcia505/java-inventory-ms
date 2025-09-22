package com.trainibit.inventory_ms.service.impl;

import com.trainibit.inventory_ms.dto.request.CategoryRequest;
import com.trainibit.inventory_ms.dto.response.CategoryResponse;
import com.trainibit.inventory_ms.error.NoSuchElementException;
import com.trainibit.inventory_ms.mapper.CategoryMapper;
import com.trainibit.inventory_ms.model.Category;
import com.trainibit.inventory_ms.repository.CategoryRepository;
import com.trainibit.inventory_ms.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public List<CategoryResponse> getAllCategories() {
        return  categoryMapper.entityToResponseAll(categoryRepository.findAll());
    }

    @Override
    public CategoryResponse createCategory(CategoryRequest categoryRequest) {
        Category newCategory = new Category();
        newCategory.setName(categoryRequest.getName());

        return categoryMapper.entityToResponse(categoryRepository.save(newCategory));
    }

    @Override
    public Category getCategory(Long idCategory) throws NoSuchElementException {
        Category category = categoryRepository.findById(idCategory).orElseThrow(() -> new NoSuchElementException("The category doesn't exist"));
        return category;
    }
}
