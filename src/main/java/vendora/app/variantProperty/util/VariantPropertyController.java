package vendora.app.variantProperty.util;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import vendora.app.variantProperty.dtos.VariantPropertyRequest;
import vendora.app.variantProperty.dtos.VariantPropertyResponse;
import vendora.app.variantProperty.enums.Property;
import vendora.app.variantProperty.service.CreateVariantProperty;
import vendora.app.variantProperty.service.DeleteVariantProperty;
import vendora.app.variantProperty.service.GetVariantProperty;
import vendora.app.variantProperty.service.SearchVariantProperty;
import vendora.app.variantProperty.service.UpdateVariantProperty;

@RestController
@RequestMapping("/api/v1/variant-properties")
@RequiredArgsConstructor
public class VariantPropertyController {

    private final CreateVariantProperty createVariantProperty;
    private final SearchVariantProperty searchVariantProperty;
    private final UpdateVariantProperty updateVariantProperty;
    private final DeleteVariantProperty deleteVariantProperty;
    private final GetVariantProperty getVariantProperty;

    // CREATE Variant Property
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VariantPropertyResponse createVariantProperty(
            @Valid @RequestBody VariantPropertyRequest request) {

        return createVariantProperty.execute(request);
    }

    // SEARCH
    @GetMapping
    public List<VariantPropertyResponse> searchVariantProperty(
            @RequestParam(required = false) Long productVariantId,
            @RequestParam(required = false) Property property,
            @RequestParam(required = false) String value) {

        return searchVariantProperty.execute(
                productVariantId, property, value);
    }

    // GET BY ID
    @GetMapping("/{variantPropertyId}")
    public VariantPropertyResponse getVariantPropertyById(
            @PathVariable Long variantPropertyId) {

        return getVariantProperty.execute(variantPropertyId);
    }

    // UPDATE
    @PutMapping("/{variantPropertyId}")
    public VariantPropertyResponse updateVariantProperty(
            @PathVariable Long variantPropertyId,
            @Valid @RequestBody VariantPropertyRequest request) {

        return updateVariantProperty.execute(variantPropertyId, request);
    }

    // DELETE
    @DeleteMapping("/{variantPropertyId}")
    public String deleteVariantProperty(
            @PathVariable Long variantPropertyId) {

        return deleteVariantProperty.execute(variantPropertyId);
    }
}
