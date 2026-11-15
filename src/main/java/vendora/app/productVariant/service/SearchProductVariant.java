package vendora.app.productVariant.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vendora.app.productVariant.dtos.ProductVariantResponse;
import vendora.app.productVariant.util.ProductVariant;
import vendora.app.productVariant.util.ProductVariantRepository;

@Service
@RequiredArgsConstructor
public class SearchProductVariant {
    private final ProductVariantRepository productVariantRepository;

    public Page<ProductVariantResponse> searchProductVariant(
            BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
        Specification<ProductVariant> specification = Specification.unrestricted();
        specification.and(ProductVariantSpecification.hasMinPrice(minPrice))
                .and(ProductVariantSpecification.hasMaxPrice(maxPrice))
                .and(ProductVariantSpecification.isAvailableForSale());
        return productVariantRepository.findAll(specification, pageable)
                .map(ProductVariantResponse::toProductVariantResponse);
    }
}
