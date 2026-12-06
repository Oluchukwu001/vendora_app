package vendora.app.cartItem.dtos;

import java.math.BigDecimal;
import java.util.List;

import vendora.app.cartItem.util.CartItem;

public record CartItemResponse(
        Long id,
        Long productvariantId,
        BigDecimal price,
        int quantity,
        String productName,
        Long cartId,
        int stock,
        List<String> imageUrl
    ) {
    public static CartItemResponse toCartItemResponse(CartItem cartItem) {
        return new CartItemResponse(cartItem.getId(), cartItem.getProductVariant().getId(),
                cartItem.getProductVariant().getPrice(), cartItem.getQuantity(),cartItem.getProductVariant().getProduct().getName(), cartItem.getCart().getId(),cartItem.getProductVariant().getStock(),cartItem.getProductVariant().getImageUrlList());
    }
}
