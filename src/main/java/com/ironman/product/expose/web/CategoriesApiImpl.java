package com.ironman.product.expose.web;

import com.ironman.product.model.api.CategoryRequest;
import com.ironman.product.service.CategoryService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;

import static jakarta.ws.rs.core.Response.Status;

@RequiredArgsConstructor
@ApplicationScoped
public class CategoriesApiImpl implements CategoriesApi {

    private final CategoryService categoryService;

    @Override
    public Response getCategories() {
        return Response
                .ok(categoryService.findAll())
                .build();
    }

    @Override
    public Response getCategoryById(Integer categoryId) {
        return Response
                .status(Status.OK)
                .entity(categoryService.findById(categoryId))
                .build();
    }

    @Override
    public Response createCategory(CategoryRequest categoryRequest) {
        return Response
                .status(Status.CREATED)
                .entity(categoryService.create(categoryRequest))
                .build();
    }

    @Override
    public Response updateCategory(Integer categoryId, CategoryRequest categoryRequest) {
        return Response
                .status(Status.OK)
                .entity(categoryService.update(categoryId, categoryRequest))
                .build();
    }

    @Override
    public Response deleteCategory(Integer categoryId) {
        categoryService.disable(categoryId);

        return Response
                .status(Status.NO_CONTENT)
                .build();
    }
}
