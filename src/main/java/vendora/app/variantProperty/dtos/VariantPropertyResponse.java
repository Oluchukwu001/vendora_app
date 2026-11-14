package vendora.app.variantProperty.dtos;

import vendora.app.variantProperty.enums.Property;
import vendora.app.variantProperty.util.VariantProperty;

public record VariantPropertyResponse(
        Long id,
        Property property,
        String value,
        Long productVariantId) {
    public static VariantPropertyResponse toVariantPropertyResponse(VariantProperty variantProperty) {
        return new VariantPropertyResponse(variantProperty.getId(), variantProperty.getProperty(),
                variantProperty.getValue(), variantProperty.getProductVariant().getId());
    }
}
