package vendora.app.category.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.category.dto.CategoryRequest;
import vendora.app.category.dto.CategoryResponse;
import vendora.app.category.util.Category;
import vendora.app.category.util.CategoryRepository;
import vendora.app.exception.BadRequestException;
import vendora.app.store.util.Store;
import vendora.app.store.util.StoreRepository;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class Updatecategory {
    private final CategoryRepository categoryRepository;
    private final StoreRepository storeRepository;

    @Transactional
    public CategoryResponse execute(Long categoryId, CategoryRequest request) {
        Category category = fetchCategory(categoryId);
        Store store = null;

        if (request.storeId() != null) {
            store = ServiceUtil.findOrThrow(storeRepository, request.storeId(), "Store");
        }
        Category newCategoryParent = null;
        if (request.categoryParentId() != null) {
            newCategoryParent = fetchCategory(request.categoryParentId());
            validateParent(category, newCategoryParent);
            category.setParentCategory(newCategoryParent);
        }
        ServiceUtil.setIfPresent(request.categoryUrl(), category::setCategoryUrl);
        ServiceUtil.setIfPresent(request.description(), category::setDescription);
        ServiceUtil.setIfPresent(request.name(), category::setName);
        category.setStore(store);
        return CategoryResponse.toCategoryResonse(categoryRepository.save(category));
    }

    private Category fetchCategory(Long id) {
        return ServiceUtil.findOrThrow(categoryRepository, id, "Category");
    }

    private void validateParent(Category category, Category newParent) {

        Category current = newParent;

        while (current != null) {

            if (current.getId().equals(category.getId())) {
                throw new BadRequestException(
                        "Circular category relationship is not allowed");
            }

            current = current.getParentCategory();
        }
    }
}
