
package vendora.app.cart.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.cart.dtos.CartResponse;
import vendora.app.cart.dtos.UpdateCartItemRequest;
import vendora.app.cart.util.Cart;
import vendora.app.cart.util.CartRepository;
import vendora.app.cartItem.util.CartItem;
import vendora.app.cartItem.util.CartItemRepository;
import vendora.app.customer.util.Customer;
import vendora.app.customer.util.CustomerRepository;
import vendora.app.exception.BadRequestException;
import vendora.app.productVariant.util.ProductVariant;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class UpdateCartItemQuantity {

    private final CustomerRepository customerRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    @Transactional
    public CartResponse execute(UpdateCartItemRequest request) {

        Customer customer = fetchCustomer(request.customerId());

        Cart cart = customer.getCart();

        if (cart == null) {
            throw new BadRequestException("Customer cart not found");
        }

        CartItem cartItem = fetchCartItem(request.cartItemId());

        validateCartItemOwnership(cart, cartItem);

        ProductVariant productVariant = cartItem.getProductVariant();

        validateQuantity(request.quantity());

        validateProductVariant(productVariant);

        validateStock(productVariant, request.quantity());

        cartItem.setQuantity(request.quantity());

        recalculateCart(cart);

        return CartResponse.toCartResponse(
                cartRepository.save(cart));
    }

    private Customer fetchCustomer(Long customerId) {

        if (customerId == null) {
            throw new BadRequestException("Customer ID can't be null");
        }

        return ServiceUtil.findOrThrow(
                customerRepository, customerId, "Customer");
    }

    private CartItem fetchCartItem(Long cartItemId) {

        if (cartItemId == null) {
            throw new BadRequestException("CartItem ID can't be null");
        }

        return ServiceUtil.findOrThrow(
                cartItemRepository, cartItemId, "CartItem");
    }

    private void validateCartItemOwnership(Cart cart, CartItem cartItem) {

        if (!cartItem.getCart().getId().equals(cart.getId())) {
            throw new BadRequestException(
                    "This cart item does not belong to this customer's cart");
        }
    }

    private void validateQuantity(int quantity) {

        if (quantity < 1) {
            throw new BadRequestException(
                    "Quantity must be at least 1");
        }
    }

    private void validateProductVariant(ProductVariant productVariant) {

        if (!productVariant.isActive()) {
            throw new BadRequestException(
                    "Product variant is unavailable");
        }
    }

    private void validateStock(ProductVariant productVariant, int quantity) {

        if (productVariant.getStock() < quantity) {
            throw new BadRequestException(
                    "Insufficient stock. Available quantity: "
                            + productVariant.getStock());
        }
    }

    private void recalculateCart(Cart cart) {

        cart.setTotalQuantity(
                cart.getCartItems().stream()
                        .mapToInt(CartItem::getQuantity)
                        .sum());

        BigDecimal totalPrice = cart.getCartItems().stream()
                .map(item -> item.getProductVariant().getPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        cart.setTotalPrice(totalPrice);
    }
}
