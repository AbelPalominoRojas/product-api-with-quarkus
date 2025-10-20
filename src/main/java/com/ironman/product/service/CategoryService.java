package com.ironman.product.service;

import com.ironman.product.model.api.CategoryDetailResponse;
import com.ironman.product.model.api.CategoryOverviewResponse;
import com.ironman.product.model.api.CategoryRequest;
import com.ironman.product.model.api.CategoryResponse;

import java.util.List;

public interface CategoryService {
    List<CategoryOverviewResponse> findAll();

    CategoryDetailResponse findById(Integer categoryId);

    CategoryResponse create(CategoryRequest categoryRequest);

    CategoryResponse update(Integer categoryId, CategoryRequest categoryRequest);

    CategoryResponse disable(Integer categoryId);
}
