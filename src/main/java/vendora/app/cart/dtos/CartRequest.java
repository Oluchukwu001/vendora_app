package vendora.app.cart.dtos;

public record CartRequest(
    Long customerId,
    Long productVariantId
) {
    
}
