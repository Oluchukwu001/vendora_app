package vendora.app.cartItem.dtos;

public record CartItemRequest(
    Long productVariantId,
    int quantity,
    Long cartId
) {
    
}
