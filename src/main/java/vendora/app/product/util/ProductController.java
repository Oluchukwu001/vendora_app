package vendora.app.product.util;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import vendora.app.exception.BadRequestException;
import vendora.app.product.dtos.ProductRequest;
import vendora.app.product.dtos.ProductResponse;
import vendora.app.product.service.CreateProduct;
import vendora.app.product.service.UpdateProduct;
import vendora.app.product.service.GetProduct;
import vendora.app.product.service.DeleteProduct;
import vendora.app.product.service.ProductSearch;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final CreateProduct createProduct;
    private final UpdateProduct updateProduct;
    private final GetProduct getProduct;
    private final DeleteProduct deleteProduct;
    private final ProductSearch productSearch;

    // CREATE PRODUCT
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(
            @Valid @RequestBody ProductRequest request) {

        return createProduct.execute(request);
    }

    // UPDATE PRODUCT
    @PatchMapping("/{productId}")
    @ResponseStatus(HttpStatus.OK)
    public ProductResponse updateProduct(
            @PathVariable Long productId,
            @RequestBody ProductRequest request) {

        return updateProduct.execute(productId, request);
    }

    // GET PRODUCT BY ID
    @GetMapping("/{productId}")
    @ResponseStatus(HttpStatus.OK)
    public ProductResponse getProduct(
            @PathVariable Long productId) {

        return getProduct.execute(productId);
    }

    // DELETE PRODUCT
    @DeleteMapping("/{productId}")
    @ResponseStatus(HttpStatus.OK)
    public String deleteProduct(
            @PathVariable Long productId) {

        return deleteProduct.execute(productId);
    }

    // SEARCH PRODUCTS
    @GetMapping("/search")
    @ResponseStatus(HttpStatus.OK)
    public Page<ProductResponse> searchProducts(
            @RequestParam(required = false) String categoryName,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) Long storeId,
            @RequestParam(required = false) String productName,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        if (page < 0 || size < 1 || size > 100) {
            throw new BadRequestException(
                    "Invalid pagination parameters");
        }

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return productSearch.search(
                categoryName,
                description,
                storeId,
                productName,
                pageable);
    }
}
