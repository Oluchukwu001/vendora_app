package vendora.app.productVariant.dtos;

import java.math.BigDecimal;
import java.util.List;

public record ProductVariantRequest(
        Long productId,
        BigDecimal price,
        int stock,
        List<String> imageList

) {
}