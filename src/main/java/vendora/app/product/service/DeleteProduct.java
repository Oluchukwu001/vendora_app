package vendora.app.product.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.exception.BadRequestException;
import vendora.app.product.util.Product;
import vendora.app.product.util.ProductRepository;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class DeleteProduct {
    private final ProductRepository productRepository;

    @Transactional
    public String execute(Long productId) {
        if (productId == null) {
            throw new BadRequestException("Product ID can't be null");
        }
        Product product = fetchProduct(productId);
        productRepository.delete(product);
        return "Product deleted successfully";
    }

    private Product fetchProduct(Long id) {
        return ServiceUtil.findOrThrow(productRepository, id, "Product");
    }

}
