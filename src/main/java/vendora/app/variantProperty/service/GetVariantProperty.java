package vendora.app.variantProperty.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.util.ServiceUtil;
import vendora.app.variantProperty.dtos.VariantPropertyResponse;
import vendora.app.variantProperty.util.VariantProperty;
import vendora.app.variantProperty.util.VariantPropertyRepository;

@Service
@RequiredArgsConstructor
public class GetVariantProperty {
    private final VariantPropertyRepository variantPropertyRepository;

    @Transactional(readOnly = true)
    public VariantPropertyResponse execute(Long variantPropertyId) {
        return VariantPropertyResponse.toVariantPropertyResponse(fetchVariantProperty(variantPropertyId));
    }

    private VariantProperty fetchVariantProperty(Long Id) {
        return ServiceUtil.findOrThrow(variantPropertyRepository, Id, "VariantProperty");
    }
}
