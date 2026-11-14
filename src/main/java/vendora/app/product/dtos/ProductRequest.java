package vendora.app.product.dtos;

import java.math.BigDecimal;
import java.util.List;

public record ProductRequest(
    Long storeId,
    Long categoryId,
    BigDecimal baseprice,
    String name,
    List<String>imageUrls,
    String description
) {

}
