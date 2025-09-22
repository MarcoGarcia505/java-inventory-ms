package com.trainibit.inventory_ms.service;

import com.trainibit.inventory_ms.dto.request.CategoryRequest;
import com.trainibit.inventory_ms.dto.response.CategoryResponse;
import com.trainibit.inventory_ms.error.NoSuchElementException;
import com.trainibit.inventory_ms.model.Category;

import java.util.List;

public interface CategoryService {
    List<CategoryResponse> getAllCategories();
    CategoryResponse createCategory(CategoryRequest categoryRequest);
    Category getCategory(Long idCategory) throws NoSuchElementException;
}
