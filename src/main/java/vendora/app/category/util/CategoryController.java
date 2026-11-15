package vendora.app.category.util;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import vendora.app.category.dto.CategoryRequest;
import vendora.app.category.dto.CategoryResponse;
import vendora.app.category.service.CreateCategory;
import vendora.app.category.service.DeleteCategoryById;
import vendora.app.category.service.GetCategoryById;
import vendora.app.category.service.Updatecategory;
import vendora.app.category.service.CategorySearch;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CreateCategory createCategory;
    private final Updatecategory updateCategory;
    private final GetCategoryById getCategoryById;
    private final DeleteCategoryById deleteCategoryById;
    private final CategorySearch categorySearch;

    // CREATE CATEGORY
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createCategory(
            @Valid @RequestBody CategoryRequest request) {

        return createCategory.execute(request);
    }

    // GET CATEGORY BY ID
    @GetMapping("/{id}")
    public CategoryResponse getCategoryById(
            @PathVariable Long id) {

        return getCategoryById.execute(id);
    }

    // UPDATE CATEGORY
    @PutMapping("/{id}")
    public CategoryResponse updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody CategoryRequest request) {

        return updateCategory.execute(id, request);
    }

    // DELETE CATEGORY
    @DeleteMapping("/{id}")
    public String deleteCategory(
            @PathVariable Long id) {

        return deleteCategoryById.execute(id);
    }

    // SEARCH CATEGORIES
    @GetMapping
    public Page<CategoryResponse> searchCategories(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) Long categoryParentId,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, size);

        return categorySearch.searchCategory(
                name,
                description,
                categoryParentId,
                pageable);
    }
}
