
package vendora.app.cart.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.cart.dtos.CartResponse;
import vendora.app.cart.util.Cart;
import vendora.app.cart.util.CartRepository;
import vendora.app.cartItem.util.CartItem;
import vendora.app.cartItem.util.CartItemRepository;
import vendora.app.customer.util.Customer;
import vendora.app.customer.util.CustomerRepository;
import vendora.app.exception.BadRequestException;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class DecreaseCartItemQuantity {

    private final CustomerRepository customerRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    @Transactional
    public CartResponse execute(Long customerId, Long cartItemId) {

        Customer customer = fetchCustomer(customerId);

        Cart cart = customer.getCart();

        if (cart == null) {
            throw new BadRequestException("Customer cart not found");
        }

        CartItem cartItem = fetchCartItem(cartItemId);

        validateCartItemOwnership(cart, cartItem);

        if (cartItem.getQuantity() <= 1) {
            cart.getCartItems().remove(cartItem);
            cartItemRepository.delete(cartItem);
        } else {
            cartItem.setQuantity(cartItem.getQuantity() - 1);
        }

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

    private void recalculateCart(Cart cart) {

        cart.setTotalQuantity(
                cart.getCartItems().stream()
                        .mapToInt(CartItem::getQuantity)
                        .sum());

        cart.setTotalPrice(
                cart.getCartItems().stream()
                        .map(item -> item.getProductVariant().getPrice()
                                .multiply(java.math.BigDecimal.valueOf(item.getQuantity())))
                        .reduce(java.math.BigDecimal.ZERO,
                                java.math.BigDecimal::add));
    }
}
