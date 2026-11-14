package vendora.app.variantProperty.service;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vendora.app.exception.BadRequestException;

import vendora.app.util.ServiceUtil;
import vendora.app.variantProperty.dtos.VariantPropertyResponse;
import vendora.app.variantProperty.enums.Property;
import vendora.app.variantProperty.util.VariantProperty;
import vendora.app.variantProperty.util.VariantPropertyRepository;

@Service
@RequiredArgsConstructor
public class SearchVariantProperty {

        private final VariantPropertyRepository variantPropertyRepository;

        // Search all variant properties using filters
        public List<VariantPropertyResponse> execute(
                        Long productVariantId,
                        Property property,
                        String value) {

                Specification<VariantProperty> specification = Specification.unrestricted();

                specification = specification
                                .and(VariantPropertySpecification.hasProductVariantId(productVariantId))
                                .and(VariantPropertySpecification.hasProperty(property))
                                .and(VariantPropertySpecification.hasValue(value));

                return variantPropertyRepository.findAll(specification).stream()
                                .map(VariantPropertyResponse::toVariantPropertyResponse).toList();
        }

        // Search one variant property by ID
        public VariantPropertyResponse findById(Long id) {

                if (id == null) {
                        throw new BadRequestException(
                                        "Variant property ID cannot be null");
                }

                VariantProperty variantProperty = ServiceUtil.findOrThrow(
                                variantPropertyRepository, id, "VariantProperty");

                return VariantPropertyResponse.toVariantPropertyResponse(
                                variantProperty);
        }
}
