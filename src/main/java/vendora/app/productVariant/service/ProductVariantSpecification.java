package vendora.app.productVariant.service;

import java.math.BigDecimal;

import org.springframework.data.jpa.domain.Specification;

import vendora.app.productVariant.util.ProductVariant;

public class ProductVariantSpecification {
    public static Specification<ProductVariant> hasMinPrice(BigDecimal minprice) {
        if (minprice == null) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> {
            return cb.greaterThanOrEqualTo(root.get("price"), minprice);
        };
    }

    public static Specification<ProductVariant> hasMaxPrice(BigDecimal maxPrice) {
        if (maxPrice == null) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> {
            return cb.greaterThanOrEqualTo(root.get("price"), maxPrice);
        };
    }

    public static Specification<ProductVariant> isAvailableForSale() {
        return (root, query, cb) -> cb.and(
                cb.isTrue(root.get("active")),
                cb.greaterThan(root.get("stock"), 0));
    }
}
