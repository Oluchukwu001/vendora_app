package vendora.app.productVariant.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.exception.BadRequestException;
import vendora.app.product.util.Product;
import vendora.app.product.util.ProductRepository;
import vendora.app.productVariant.dtos.ProductVariantRequest;
import vendora.app.productVariant.dtos.ProductVariantResponse;
import vendora.app.productVariant.util.ProductVariant;
import vendora.app.productVariant.util.ProductVariantRepository;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class UpdateProductVariant {
    private final ProductRepository productRepository;
    private final ProductVariantRepository productVariantRepository;
    @Transactional 
    public ProductVariantResponse execute(Long productVariantId, ProductVariantRequest request) {
        validateIds(productVariantId, request.productId());
        Product product = fetchProduct(request.productId());
        ProductVariant productVariant = fetchProductVariant(productVariantId);
        ServiceUtil.setIfPresent(request.imageList(), productVariant::setImageUrlList);
        ServiceUtil.setIfPresent(request.price(), productVariant::setPrice);
        ServiceUtil.setIfPresent(request.stock(), productVariant::setStock);
        productVariant.setProduct(product);
        return ProductVariantResponse.toProductVariantResponse(productVariantRepository.save(productVariant));
    }

    private ProductVariant fetchProductVariant(Long Id) {
        return ServiceUtil.findOrThrow(productVariantRepository, Id, "ProductVariant");
    }

    private Product fetchProduct(Long Id) {
        return ServiceUtil.findOrThrow(productRepository, Id, "Product");
    }

    private void validateIds(Long productVariantId, Long productId) {
        if (productVariantId == null) {
            throw new BadRequestException("Product variant ID can't be null");
        }
        if (productId == null) {
            throw new BadRequestException("Product ID can't be null");
        }
    }

}
