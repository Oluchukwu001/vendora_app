package vendora.app.variantProperty.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vendora.app.exception.BadRequestException;
import vendora.app.util.ServiceUtil;
import vendora.app.variantProperty.util.VariantProperty;
import vendora.app.variantProperty.util.VariantPropertyRepository;

@Service 
@RequiredArgsConstructor 
public class DeleteVariantProperty {
    private final VariantPropertyRepository variantPropertyRepository;
    
    public String execute(Long variantPropertyId){
        if(variantPropertyId == null){
            throw new BadRequestException("Variant property ID can't be null");
        }
        VariantProperty variantProperty = fethVariantProperty(variantPropertyId);
        variantPropertyRepository.delete(variantProperty);
        return "Variant property deleted successfully ";
    }
    private VariantProperty fethVariantProperty(Long Id){
        return ServiceUtil.findOrThrow(variantPropertyRepository, Id, "VariantProperty");
    }
    
}
