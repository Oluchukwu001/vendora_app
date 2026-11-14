package vendora.app.variantProperty.util;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vendora.app.productVariant.util.ProductVariant;
import vendora.app.util.BaseEntity;
import vendora.app.variantProperty.enums.Property;
@Entity 
@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
public class VariantProperty extends BaseEntity {
    @Enumerated(EnumType.STRING)
    private Property property;
    private String value;
    @ManyToOne ()
    @JoinColumn (name = "product_variant_id",nullable = false)
    private ProductVariant productVariant;
}
