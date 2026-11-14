package vendora.app.product.dtos;

import java.math.BigDecimal;
import java.util.List;

import vendora.app.product.util.Product;

public record ProductResponse(
        Long id,
        Long storeId,
        Long categoryId,
        BigDecimal baseprice,
        String name,
        List<String> imageUrls,
        String description) {
    public static ProductResponse toProductResponse(Product product) {
        return new ProductResponse(product.getId(), product.getStore().getId(), product.getCategory().getId(),
                product.getBasePrice(), product.getName(), product.getImageUrls(), product.getDescription());
    }
}
