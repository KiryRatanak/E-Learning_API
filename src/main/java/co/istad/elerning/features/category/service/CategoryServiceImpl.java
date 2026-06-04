package co.istad.elerning.features.category.service;

import co.istad.elerning.features.category.Category;
import co.istad.elerning.features.category.CategoryMapper;
import co.istad.elerning.features.category.CategoryRepository;
import co.istad.elerning.features.category.dto.CategoryRequest;
import co.istad.elerning.features.category.dto.CategoryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public List<CategoryResponse> createCategories(List<CategoryRequest> requests) {
        List<CategoryResponse> responses = new ArrayList<>();

        for (CategoryRequest request : requests) {
            // 1. Skip or throw error if name exists
            if (categoryRepository.existsByName(request.name())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Category " + request.name() + " already exists");
            }

            // 2. Map, save, and add to response list
            Category category = categoryMapper.fromRequestToEntity(request);
            Category savedCategory = categoryRepository.save(category);
            responses.add(categoryMapper.fromEntityToResponse(savedCategory));
        }

        return responses;
    }

    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        if (categoryRepository.existsByName(request.name())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Category name already exists");
        }

        Category category = categoryMapper.fromRequestToEntity(request);

        Category savedCategory = categoryRepository.save(category);

        return categoryMapper.fromEntityToResponse(savedCategory);
    }

    @Override
    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream()
                .filter(category -> !category.getIsDeleted())
                .map(categoryMapper::fromEntityToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryResponse getCategoryById(Integer id) {
        Category category = categoryRepository.findById(id)
                .filter(cat -> !cat.getIsDeleted())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found with id: " + id));

        return categoryMapper.fromEntityToResponse(category);
    }

    @Override
    public CategoryResponse updateCategory(Integer id, CategoryRequest request) {
        Category existingCategory = categoryRepository.findById(id)
                .filter(cat -> !cat.getIsDeleted())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found with id: " + id));

        if (!existingCategory.getName().equals(request.name()) && categoryRepository.existsByName(request.name())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Category name already exists");
        }

        categoryMapper.updateEntityFromRequest(existingCategory, request);

        Category updatedCategory = categoryRepository.save(existingCategory);
        return categoryMapper.fromEntityToResponse(updatedCategory);
    }

    @Override
    public void deleteCategory(Integer id) {
        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found with id: " + id));

        existingCategory.setIsDeleted(true);

        categoryRepository.save(existingCategory);
    }

    @Override
    public CategoryResponse patchCategory(Integer id, CategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"));

        if (request.name() != null && !request.name().isBlank() && !request.name().equals(category.getName())) {
            if (categoryRepository.existsByName(request.name())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Category name already exists");
            }
        }

        categoryMapper.updateEntityFromRequest(category, request);

        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.fromEntityToResponse(savedCategory);
    }
}