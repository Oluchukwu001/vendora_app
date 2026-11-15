package vendora.app.product.service;

import org.springframework.data.jpa.domain.Specification;

import vendora.app.product.util.Product;

public class ProductSpecification {
    public static Specification<Product> hasName(String name) {
        if (name == null || name.isBlank()) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> {
            return cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
        };
    }

    public static Specification<Product> hasDescription(String description) {
        if (description == null || description.isBlank()) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> {
            return cb.like(cb.lower(root.get("description")), "%" + description.toLowerCase() + "%");
        };
    }

    public static Specification<Product> hasStoreId(Long storeId) {
        if (storeId == null) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> cb.equal(root.get("store").get(("id")), storeId);

    }

    public static Specification<Product> hasCategoryName(String name) {
        if (name == null || name.isBlank()) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> {
            return cb.like(cb.lower(root.get("category").get("name")), "%" + name.toLowerCase() + "%");
        };
    }

}
