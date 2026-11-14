package vendora.app.productVariant.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.product.util.Product;
import vendora.app.product.util.ProductRepository;
import vendora.app.productVariant.dtos.ProductVariantRequest;
import vendora.app.productVariant.dtos.ProductVariantResponse;
import vendora.app.productVariant.util.ProductVariant;
import vendora.app.productVariant.util.ProductVariantRepository;
import vendora.app.productVariant.util.SKUGenerator;
import vendora.app.util.ServiceUtil;
import vendora.app.util.ValidationUtil;

@Service
@RequiredArgsConstructor
public class CreateProductvariant {
    private final ProductVariantRepository productVariantRepository;
    private final ProductRepository productRepository;
    private final SKUGenerator skuGenerator;

    @Transactional
    public ProductVariantResponse execute(ProductVariantRequest request) {
        validateProductVariant(request);
        Product product = fetchProduct(request.productId());
        ProductVariant productVariant = new ProductVariant();
        productVariant.setPrice(request.price());
        productVariant.setImageUrlList(request.imageList());
        productVariant.setStock(request.stock());
        productVariant.setSku(skuGenerator.generateSKU());
        productVariant.setProduct(product);
        return ProductVariantResponse.toProductVariantResponse(productVariantRepository.save(productVariant));
    }

    private Product fetchProduct(Long id) {
        return ServiceUtil.findOrThrow(productRepository, id, "Product");
    }

    private void validateProductVariant(ProductVariantRequest request) {
        ValidationUtil.requireNonNegative(request.productId(), "Product ID can't be negative");
        ValidationUtil.requirePositive(request.price(), "Price must be a postive number");
        ValidationUtil.requireNotEmpty(request.imageList(), "Image list can't be empty");
        ValidationUtil.requireNonNegative(request.stock(), "Stock quantity can be negative");
    }
}
