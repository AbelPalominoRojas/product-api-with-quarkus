package com.ironman.product.service.impl;

import com.ironman.product.config.StatusConfig;
import com.ironman.product.mapper.CategoryMapper;
import com.ironman.product.model.api.CategoryDetailResponse;
import com.ironman.product.model.api.CategoryOverviewResponse;
import com.ironman.product.model.api.CategoryRequest;
import com.ironman.product.model.api.CategoryResponse;
import com.ironman.product.model.entity.Category;
import com.ironman.product.repository.CategoryRepository;
import com.ironman.product.service.CategoryService;
import com.ironman.product.util.StringHelper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.List;

import static com.ironman.product.exception.ExceptionCatalog.CATEGORY_NOT_FOUND;
import static com.ironman.product.util.Constant.REPLACEMENT_CHARACTER;
import static java.util.Optional.ofNullable;

@RequiredArgsConstructor
@ApplicationScoped
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    private final StatusConfig statusConfig;

    @Override
    public List<CategoryOverviewResponse> findAll() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toOverviewResponse)
                .toList();
    }

    @Override
    public CategoryDetailResponse findById(Integer categoryId) {
        var category = getCategoryOrThrow(categoryId);

        return categoryMapper.toDetailResponse(category);
    }

    @Transactional
    @Override
    public CategoryResponse create(CategoryRequest categoryRequest) {
        var category = categoryMapper.toEntity(categoryRequest);
        category.setStatus(statusConfig.enabled());
        category.setUrlKey(generateUrlKey(categoryRequest.getName()));

        categoryRepository.persist(category);

        return categoryMapper.toResponse(category);
    }

    @Transactional
    @Override
    public CategoryResponse update(Integer categoryId, CategoryRequest categoryRequest) {
        var category = getCategoryOrThrow(categoryId);

        category.setUrlKey(generateUrlKey(categoryRequest.getName()));
        categoryMapper.updateEntity(category, categoryRequest);

        categoryRepository.persist(category);

        return categoryMapper.toResponse(category);
    }

    @Transactional
    @Override
    public CategoryResponse disable(Integer categoryId) {
        var category = getCategoryOrThrow(categoryId);

        category.setStatus(statusConfig.disabled());

        categoryRepository.persist(category);

        return categoryMapper.toResponse(category);
    }


    private Category getCategoryOrThrow(Integer categoryId) {
        return categoryRepository.findByIdOptional(categoryId)
                .orElseThrow(() -> CATEGORY_NOT_FOUND.buildException(categoryId));
    }

    private String generateUrlKey(String input) {
        return ofNullable(input)
                .map(StringHelper::removeAccents)
                .map(StringHelper::removePunctuation)
                .map(value -> StringHelper.replaceWhitespace(value, REPLACEMENT_CHARACTER))
                .map(String::toLowerCase)
                .orElse(input);
    }
}
