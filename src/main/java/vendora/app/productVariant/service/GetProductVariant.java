package vendora.app.productVariant.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.productVariant.dtos.ProductVariantResponse;
import vendora.app.productVariant.util.ProductVariantRepository;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class GetProductVariant {
    private final ProductVariantRepository productVariantRepository;

    @Transactional(readOnly = true)
    public ProductVariantResponse execute(Long productVariantId) {
        return ProductVariantResponse.toProductVariantResponse(
                ServiceUtil.findOrThrow(productVariantRepository, productVariantId, "ProductVariant"));
    }

}
