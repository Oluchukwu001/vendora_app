package vendora.app.product.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.category.util.Category;
import vendora.app.category.util.CategoryRepository;
import vendora.app.product.dtos.ProductRequest;
import vendora.app.product.dtos.ProductResponse;
import vendora.app.product.util.Product;
import vendora.app.product.util.ProductRepository;
import vendora.app.store.util.Store;
import vendora.app.store.util.StoreRepository;
import vendora.app.util.ServiceUtil;
import vendora.app.util.ValidationUtil;

@Service
@RequiredArgsConstructor
public class CreateProduct {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final StoreRepository storeRepository;

    @Transactional
    public ProductResponse execute(ProductRequest request) {
        validateProductRequest(request);
        Store store = fetchStore(request.storeId());
        Category category = fetchCategory(request.categoryId());
        Product product = new Product();
        product.setBasePrice(request.baseprice());
        product.setCategory(category);
        product.setDescription(request.description());
        product.setImageUrls(request.imageUrls());
        product.setName(request.name());
        product.setStore(store);
        return ProductResponse.toProductResponse(productRepository.save(product));
    }

    private void validateProductRequest(ProductRequest request) {
        ValidationUtil.requirePositive(request.categoryId(), "Category ID must positive");
        ValidationUtil.requirePositive(request.storeId(), "Store ID must be positive");
        ValidationUtil.requireNonBlank(request.description(), "Description required");
        ValidationUtil.requireNonBlank(request.name(), "Name required");
        ValidationUtil.requireNotEmpty(request.imageUrls(), "product image required");
        ValidationUtil.requirePositive(request.baseprice(), "Base price must be positive");
    }

    private Store fetchStore(Long storeId) {
        return ServiceUtil.findOrThrow(storeRepository, storeId, "Store");
    }

    private Category fetchCategory(Long categoryId) {
        return ServiceUtil.findOrThrow(categoryRepository, categoryId, "Category");
    }

}
