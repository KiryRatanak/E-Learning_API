package co.istad.elerning.features.category.service;

import co.istad.elerning.features.category.dto.CategoryRequest;
import co.istad.elerning.features.category.dto.CategoryResponse;

import java.util.List;

public interface CategoryService {

    CategoryResponse createCategory(CategoryRequest request);

    List<CategoryResponse> getAllCategories();

    List<CategoryResponse> createCategories(List<CategoryRequest> requests);

    CategoryResponse getCategoryById(Integer id);

    CategoryResponse updateCategory(Integer id, CategoryRequest request);

    void deleteCategory(Integer id);

    CategoryResponse patchCategory(Integer id, CategoryRequest request);
}