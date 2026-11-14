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
public class ChangeProductVariantStatus {

    private final ProductVariantRepository productVariantRepository;

    @Transactional
    public String execute(Long productVariantId, boolean active) {

        if (productVariantId == null) {
            throw new BadRequestException(
                    "Product variant ID cannot be null");
        }

        ProductVariant productVariant = ServiceUtil.findOrThrow(
                productVariantRepository,
                productVariantId,
                "ProductVariant");

        productVariant.setActive(active);

        return active
                ? "Product variant activated successfully"
                : "Product variant deactivated successfully";
    }
}
