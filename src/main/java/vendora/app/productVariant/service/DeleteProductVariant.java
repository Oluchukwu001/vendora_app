package vendora.app.productVariant.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.exception.BadRequestException;
import vendora.app.productVariant.util.ProductVariant;
import vendora.app.productVariant.util.ProductVariantRepository;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class DeleteProductVariant {
    private final ProductVariantRepository productVariantRepository;

    @Transactional
    public String execute(Long productVariantId) {

        if (productVariantId == null) {
            throw new BadRequestException(
                    "Product variant ID cannot be null");
        }

        ProductVariant productVariant = fetchProductVariant(productVariantId);

        productVariantRepository.delete(productVariant);

        return "Product variant deleted successfully";
    }

    private ProductVariant fetchProductVariant(Long productvariantId) {
        return ServiceUtil.findOrThrow(productVariantRepository, productvariantId, "ProductVariant");
    }
}
