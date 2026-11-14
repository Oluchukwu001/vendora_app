package vendora.app.category.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vendora.app.category.dto.CategoryRequest;
import vendora.app.category.dto.CategoryResponse;
import vendora.app.category.util.Category;
import vendora.app.category.util.CategoryRepository;
import vendora.app.exception.BadRequestException;
import vendora.app.store.util.Store;
import vendora.app.store.util.StoreRepository;
import vendora.app.util.ServiceUtil;
import vendora.app.util.ValidationUtil;

@Service
@RequiredArgsConstructor
public class CreateCategory {
    private final CategoryRepository categoryRepository;
    private final StoreRepository storeRepository;

    public CategoryResponse execute(CategoryRequest request) {
        if (request == null) {
            throw new BadRequestException("Category request cannot be null");
        }

        validatecategoryRequest(request);
        Category categoryParent = null;
        if (request.categoryParentId() != null) {
            categoryParent = ServiceUtil.findOrThrow(categoryRepository, request.categoryParentId(), "Category ");
        }
        Store store = null;

        if (request.storeId() != null) {
            store = ServiceUtil.findOrThrow(storeRepository, request.storeId(), "Store");
        }
        Category category = new Category();
        category.setName(request.name());
        category.setDescription(request.description());
        category.setCategoryUrl(request.categoryUrl());
        category.setParentCategory(categoryParent);
        category.setStore(store);
        return CategoryResponse.toCategoryResonse(categoryRepository.save(category));
    }

    private void validatecategoryRequest(CategoryRequest request) {
        ValidationUtil.requireNonBlank(request.name(), "Name  required");
        ValidationUtil.requireNonBlank(request.description(), "Description  required");
    }

}
