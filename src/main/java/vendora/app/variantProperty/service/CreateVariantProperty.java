package vendora.app.variantProperty.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.exception.BadRequestException;
import vendora.app.productVariant.util.ProductVariant;
import vendora.app.productVariant.util.ProductVariantRepository;
import vendora.app.util.ServiceUtil;
import vendora.app.util.ValidationUtil;
import vendora.app.variantProperty.dtos.VariantPropertyRequest;
import vendora.app.variantProperty.dtos.VariantPropertyResponse;
import vendora.app.variantProperty.util.VariantProperty;
import vendora.app.variantProperty.util.VariantPropertyRepository;

@Service
@RequiredArgsConstructor
public class CreateVariantProperty {
    private final VariantPropertyRepository variantPropertyRepository;
    private final ProductVariantRepository productVariantRepository;

    @Transactional
    public VariantPropertyResponse execute(VariantPropertyRequest request) {
        validateVariantPropertyRequest(request);
        ProductVariant productVariant = fetchProductVariant(request.productVariantId());
        VariantProperty variantProperty = new VariantProperty();
        variantProperty.setProperty(request.property());
        variantProperty.setValue(request.value());
        variantProperty.setProductVariant(productVariant);
        return VariantPropertyResponse.toVariantPropertyResponse(variantPropertyRepository.save(variantProperty));
    }

    private ProductVariant fetchProductVariant(Long productVariantId) {
        if (productVariantId == null) {
            throw new BadRequestException("ProductVariant ID can't be null");
        }
        return ServiceUtil.findOrThrow(productVariantRepository, productVariantId, "ProductVariant");
    }

    private void validateVariantPropertyRequest(VariantPropertyRequest request) {
        if (request.productVariantId() == null) {
            throw new BadRequestException("Product variant ID can't be null");
        }
        ValidationUtil.requireNonBlank(request.value(), "Value required");
    }
}
