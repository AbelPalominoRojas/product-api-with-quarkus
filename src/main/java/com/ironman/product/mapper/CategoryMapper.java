package com.ironman.product.mapper;

import com.ironman.product.model.api.CategoryDetailResponse;
import com.ironman.product.model.api.CategoryOverviewResponse;
import com.ironman.product.model.api.CategoryRequest;
import com.ironman.product.model.api.CategoryResponse;
import com.ironman.product.model.entity.Category;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;


import static org.mapstruct.MappingConstants.ComponentModel;

@Mapper(
        componentModel = ComponentModel.JAKARTA_CDI,
        uses = {MapStatus.class},
        injectionStrategy = InjectionStrategy.CONSTRUCTOR

)
public interface CategoryMapper {

    CategoryOverviewResponse toOverviewResponse(Category category);

    CategoryDetailResponse toDetailResponse(Category category);

    CategoryResponse toResponse(Category category);


    Category toEntity(CategoryRequest categoryRequest);

    void updateEntity(@MappingTarget Category category, CategoryRequest categoryRequest);

}
