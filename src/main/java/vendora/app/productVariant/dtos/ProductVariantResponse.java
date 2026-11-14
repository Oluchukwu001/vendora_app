package vendora.app.productVariant.dtos;

import java.math.BigDecimal;
import java.util.List;

import vendora.app.productVariant.util.ProductVariant;

public record ProductVariantResponse(
        Long id,
        Long productId,
        BigDecimal price,
        String sku,
        int stock,
        List<String> imageList) {
    public static ProductVariantResponse toProductVariantResponse(ProductVariant productVariant) {
        return new ProductVariantResponse(productVariant.getId(), productVariant.getProduct().getId(),
                productVariant.getPrice(), productVariant.getSku(), productVariant.getStock(),
                productVariant.getImageUrlList());
    }
}