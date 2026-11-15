package vendora.app.product.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.category.util.Category;
import vendora.app.category.util.CategoryRepository;
import vendora.app.exception.BadRequestException;
import vendora.app.exception.UnauthorizedException;
import vendora.app.product.dtos.ProductRequest;
import vendora.app.product.dtos.ProductResponse;
import vendora.app.product.util.Product;
import vendora.app.product.util.ProductRepository;
import vendora.app.store.util.Store;
import vendora.app.store.util.StoreRepository;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class UpdateProduct {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final StoreRepository storeRepository;

    @Transactional
    public ProductResponse execute(Long productId, ProductRequest request) {
        if (productId == null) {
            throw new BadRequestException("Product ID can't be null");
        }
        validateID(request);
        Store store = fetchStore(request.storeId());
        Product product = fetchProduct(productId);
        if(!product.getStore().getId().equals(store.getId())){
            throw new UnauthorizedException("Product don't below to this store");
        }
        ServiceUtil.setIfPresent(request.baseprice(), product::setBasePrice);
        ServiceUtil.setIfPresent(request.imageUrls(), product::setImageUrls);
        ServiceUtil.setIfPresent(request.name(), product::setName);
        ServiceUtil.setIfPresent(request.description(), product::setDescription);
        product.setStore(store);
        if (request.categoryId() != null) {
            product.setCategory(fetchCategory(request.categoryId()));
        }
       
        return ProductResponse.toProductResponse(productRepository.save(product));
    }

    private void validateID(ProductRequest request) {
        if (request.storeId() == null) {
            throw new BadRequestException("Store ID can't be null");
        }

    }

    private Product fetchProduct(Long productId) {
        return ServiceUtil.findOrThrow(productRepository, productId, "Product");
    }

    private Store fetchStore(Long storeId) {
        return ServiceUtil.findOrThrow(storeRepository, storeId, "Store");
    }

    private Category fetchCategory(Long categoryId) {
        return ServiceUtil.findOrThrow(categoryRepository, categoryId, "Category");
    }
}
