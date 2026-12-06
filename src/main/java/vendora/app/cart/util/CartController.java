package vendora.app.cart.util;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import vendora.app.cart.dtos.CartRequest;
import vendora.app.cart.dtos.CartResponse;
import vendora.app.cart.dtos.UpdateCartItemRequest;
import vendora.app.cart.service.AddToCart;
import vendora.app.cart.service.RemoveFromCart;
import vendora.app.cart.service.DecreaseCartItemQuantity;
import vendora.app.cart.service.UpdateCartItemQuantity;

@RestController
@RequestMapping("/api/v1/carts")
@RequiredArgsConstructor
public class CartController {

    private final AddToCart addToCart;
    private final RemoveFromCart removeFromCart;
    private final DecreaseCartItemQuantity decreaseCartItemQuantity;
    private final UpdateCartItemQuantity updateCartItemQuantity;

    @PostMapping("/items")
    public ResponseEntity<CartResponse> addToCart(
            @Valid @RequestBody CartRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(addToCart.execute(request));
    }

    @DeleteMapping("/{customerId}/items/{cartItemId}")
    public ResponseEntity<CartResponse> removeFromCart(
            @PathVariable Long customerId,
            @PathVariable Long cartItemId) {

        return ResponseEntity.ok(
                removeFromCart.execute(customerId, cartItemId));
    }

    @PatchMapping("/{customerId}/items/{cartItemId}/decrease")
    public ResponseEntity<CartResponse> decreaseQuantity(
            @PathVariable Long customerId,
            @PathVariable Long cartItemId) {

        return ResponseEntity.ok(
                decreaseCartItemQuantity.execute(customerId, cartItemId));
    }

    @PatchMapping("/items/quantity")
    public ResponseEntity<CartResponse> updateCartItemQuantity(
            @Valid @RequestBody UpdateCartItemRequest request) {

        return ResponseEntity.ok(
                updateCartItemQuantity.execute(request));
    }
}