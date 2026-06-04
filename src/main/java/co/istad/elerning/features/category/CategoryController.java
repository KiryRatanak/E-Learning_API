package co.istad.elerning.features.category;

import co.istad.elerning.features.category.dto.CategoryRequest;
import co.istad.elerning.features.category.dto.CategoryResponse;
import co.istad.elerning.features.category.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping("/batch")
    @ResponseStatus(HttpStatus.CREATED)
    public List<CategoryResponse> createCategories(@Valid @RequestBody List<CategoryRequest> requests) {
        return categoryService.createCategories(requests);
    }

    @PatchMapping("/{id}")
    public CategoryResponse patchCategory(@PathVariable Integer id, @RequestBody CategoryRequest request) {
        return categoryService.patchCategory(id, request);
    }

    @GetMapping
    public List<CategoryResponse> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/{id}")
    public CategoryResponse getCategoryById(@PathVariable Integer id) {
        return categoryService.getCategoryById(id);
    }

    @PutMapping("/{id}")
    public CategoryResponse updateCategory(
            @PathVariable Integer id,
            @Valid @RequestBody CategoryRequest request) {
        return categoryService.updateCategory(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCategory(@PathVariable Integer id) {
        categoryService.deleteCategory(id);
    }
}