package vendora.app.cart.dtos;

public record UpdateCartItemRequest(
        Long customerId,
        Long cartItemId,
        int quantity) {
}