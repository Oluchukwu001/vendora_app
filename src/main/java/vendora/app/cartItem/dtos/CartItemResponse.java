package vendora.app.cartItem.dtos;

import java.math.BigDecimal;

import vendora.app.cartItem.util.CartItem;

public record CartItemResponse(
        Long id,
        Long productvariantId,
        BigDecimal price,
        int quantity,
        Long cartId) {
    public static CartItemResponse toCartItemResponse(CartItem cartItem) {
        return new CartItemResponse(cartItem.getId(), cartItem.getProductVariant().getId(),
                cartItem.getProductVariant().getPrice(), cartItem.getQuantity(), cartItem.getCart().getId());
    }
}
