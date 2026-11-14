package vendora.app.variantProperty.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.exception.BadRequestException;
import vendora.app.util.ServiceUtil;
import vendora.app.util.ValidationUtil;
import vendora.app.variantProperty.dtos.VariantPropertyRequest;
import vendora.app.variantProperty.dtos.VariantPropertyResponse;
import vendora.app.variantProperty.util.VariantProperty;
import vendora.app.variantProperty.util.VariantPropertyRepository;

@Service
@RequiredArgsConstructor
public class UpdateVariantProperty {

    private final VariantPropertyRepository variantPropertyRepository;

    @Transactional
    public VariantPropertyResponse execute(
            Long variantPropertyId,
            VariantPropertyRequest request) {

        if (variantPropertyId == null) {
            throw new BadRequestException("Variant property ID cannot be null");
        }

        validateRequest(request);

        VariantProperty variantProperty = ServiceUtil.findOrThrow(variantPropertyRepository, variantPropertyId,
                "VariantProperty");

        variantProperty.setProperty(request.property());
        variantProperty.setValue(request.value());

        return VariantPropertyResponse.toVariantPropertyResponse(variantPropertyRepository.save(variantProperty));
    }

    private void validateRequest(VariantPropertyRequest request) {
        if (request == null || request.property() == null) {
            throw new BadRequestException(
                    "Property and value are required");
        }

        ValidationUtil.requireNonBlank(
                request.value(),
                "Property value cannot be empty");
    }
}