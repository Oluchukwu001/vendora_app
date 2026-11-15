package vendora.app.variantProperty.dtos;

import vendora.app.variantProperty.enums.Property;

public record VariantPropertyRequest(
    Long productVariantId,
    Property property,
    String value
) {
} 

