package com.trainibit.inventory_ms.mapper;

import com.trainibit.inventory_ms.dto.response.CategoryResponse;
import com.trainibit.inventory_ms.model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryMapper {
    public CategoryResponse entityToResponse(Category category) {
        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setId(category.getId());
        categoryResponse.setName(category.getName());

        return categoryResponse;
    }

    public List<CategoryResponse> entityToResponseAll(List<Category> categories) {
        List<CategoryResponse> allCategories = new ArrayList<>();
        categories.forEach(item -> allCategories.add(entityToResponse(item)));

        return allCategories;
    }
}
