package vendora.app.product.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.exception.BadRequestException;
import vendora.app.product.dtos.ProductResponse;
import vendora.app.product.util.Product;
import vendora.app.product.util.ProductRepository;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class GetProduct {
    private final ProductRepository productRepository;

    @Transactional(readOnly = true)
    public ProductResponse execute(Long productId) {
        if (productId == null || productId <= 0) {
            throw new BadRequestException("Invalid Product ID");
        }
        return ProductResponse.toProductResponse(fetchProduct(productId));
    }

    private Product fetchProduct(Long id) {
        return ServiceUtil.findOrThrow(productRepository, id, "Product");
    }

}
