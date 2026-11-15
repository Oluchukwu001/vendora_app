
package vendora.app.product.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vendora.app.product.dtos.ProductResponse;
import vendora.app.product.util.Product;
import vendora.app.product.util.ProductRepository;

@Service
@RequiredArgsConstructor
public class ProductSearch {

    private final ProductRepository productRepository;

    public Page<ProductResponse> search(
            String categoryName,
            String description,
            Long storeId,
            String productName,
            Pageable pageable) {

        Specification<Product> specification = Specification.unrestricted();

        specification = specification
                .and(ProductSpecification.hasCategoryName(categoryName))
                .and(ProductSpecification.hasDescription(description))
                .and(ProductSpecification.hasName(productName))
                .and(ProductSpecification.hasStoreId(storeId));

        return productRepository.findAll(specification, pageable)
                .map(ProductResponse::toProductResponse);
    }
}
