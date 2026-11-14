package vendora.app.variantProperty.service;

import org.springframework.data.jpa.domain.Specification;

import vendora.app.variantProperty.enums.Property;
import vendora.app.variantProperty.util.VariantProperty;



public class VariantPropertySpecification {

    public static Specification<VariantProperty> hasProductVariantId(
            Long productVariantId) {

        if (productVariantId == null) {
            return Specification.unrestricted();
        }

        return (root, query, cb) ->
                cb.equal(
                        root.get("productVariant").get("id"),
                        productVariantId);
    }

    public static Specification<VariantProperty> hasProperty(
            Property property) {

        if (property == null) {
            return Specification.unrestricted();
        }

        return (root, query, cb) ->
                cb.equal(root.get("property"), property);
    }

    public static Specification<VariantProperty> hasValue(String value) {

        if (value == null || value.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) ->
                cb.like(
                        cb.lower(root.get("value")),
                        "%" + value.toLowerCase() + "%");
    }
}

