package vendora.app.productVariant.util;

import java.util.UUID;

import org.springframework.stereotype.Component;
@Component 
public class SKUGenerator {
    public String generateSKU(){
        UUID sku = UUID.randomUUID();
        sku.toString()
        .replace("-", "")
        .substring(0, 12)
        .toUpperCase();
        return "VEN"+sku;
    }
}
