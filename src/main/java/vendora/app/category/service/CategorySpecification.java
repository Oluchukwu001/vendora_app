package vendora.app.category.service;

import org.springframework.data.jpa.domain.Specification;

import vendora.app.category.util.Category;

public class CategorySpecification {
    public static Specification<Category> hasName(String name) {
        if (name == null || name.isBlank()) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> {
            return cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
        };
    }

    public static Specification<Category> hasDescription(String description) {
        if (description == null || description.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> {
            return cb.like(
                    cb.lower(root.get("description")),
                    "%" + description.toLowerCase() + "%");
        };
    }

    public static Specification<Category> isActive() {
        return (root, query, cb) -> {
            return cb.isTrue(root.get("active"));
        };
    }

    public static Specification<Category> isRootCategory() {
        return (root, query, cb) -> {
            return cb.isNull(root.get("parentCategory"));
        };
    }

    public static Specification<Category> hasParentId(Long parentId) {
        if (parentId == null) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> {
            return cb.equal(root.get("parentCategory").get("id"), parentId);
        };
    }
}
