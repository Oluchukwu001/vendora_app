package vendora.app.productVariant.util;

import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import vendora.app.productVariant.dtos.ProductVariantRequest;
import vendora.app.productVariant.dtos.ProductVariantResponse;
import vendora.app.productVariant.service.ChangeProductVariantStatus;
import vendora.app.productVariant.service.CreateProductvariant;
import vendora.app.productVariant.service.DeleteProductVariant;
import vendora.app.productVariant.service.GetProductVariant;
import vendora.app.productVariant.service.SearchProductVariant;
import vendora.app.productVariant.service.UpdateProductVariant;

@RestController
@RequestMapping("/api/v1/product-variants")
@RequiredArgsConstructor
public class ProductVariantController {

    private final CreateProductvariant createProductvariant;
    private final UpdateProductVariant updateProductVariant;
    private final DeleteProductVariant deleteProductVariant;
    private final SearchProductVariant searchProductVariant;
    private final GetProductVariant getProductVariant;
    private final ChangeProductVariantStatus changeProductVariantStatus;

    // CREATE PRODUCT VARIANT
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductVariantResponse createProductVariant(
            @RequestBody ProductVariantRequest request) {

        return createProductvariant.execute(request);
    }

    // UPDATE PRODUCT VARIANT
    @PutMapping("/{productVariantId}")
    public ProductVariantResponse updateProductVariant(
            @PathVariable Long productVariantId,
            @RequestBody ProductVariantRequest request) {

        return updateProductVariant.execute(productVariantId, request);
    }

    // SEARCH PRODUCT VARIANTS BY PRICE
    @GetMapping
    public Page<ProductVariantResponse> searchProductVariant(
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam (defaultValue = "10") int size,
            @RequestParam (defaultValue = "0") int page
        ) {
            Pageable  pageable = PageRequest.of(page, size);

        return searchProductVariant.searchProductVariant(minPrice, maxPrice,pageable);
    }

    // DELETE PRODUCT VARIANT
    @DeleteMapping("/{productVariantId}")
    public String deleteProductVariant(
            @PathVariable Long productVariantId) {

        return deleteProductVariant.execute(productVariantId);
    }

    // GET PRODUCTVARIANT BY ID
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{productVariantId}")
    public ProductVariantResponse getProductVariant(@PathVariable Long productVariantId) {
        return getProductVariant.execute(productVariantId);
    }

    @PatchMapping("/{productVariantId}/status")
    public String changeProductVariantStatus(
            @PathVariable Long productVariantId,
            @RequestParam boolean active) {

        return changeProductVariantStatus.execute(
                productVariantId, active);
    }
}
