package vendora.app.cart.dtos;

import java.math.BigDecimal;
import java.util.List;

import vendora.app.cart.util.Cart;
import vendora.app.cartItem.dtos.CartItemResponse;

public record CartResponse(
        Long cartId,
        int totalQuantity,
        BigDecimal totalPrice,
        List<CartItemResponse> items) {
    public static  CartResponse toCartResponse(Cart cart) {
        return new CartResponse(cart.getId(), cart.getTotalQuantity(), cart.getTotalPrice(),
                cart.getCartItems().stream().map(CartItemResponse::toCartItemResponse).toList());
    }
}