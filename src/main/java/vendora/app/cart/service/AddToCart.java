
package vendora.app.cart.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.cart.dtos.CartRequest;
import vendora.app.cart.dtos.CartResponse;
import vendora.app.cart.util.Cart;
import vendora.app.cart.util.CartRepository;
import vendora.app.cartItem.util.CartItem;
import vendora.app.customer.util.Customer;
import vendora.app.customer.util.CustomerRepository;
import vendora.app.exception.BadRequestException;
import vendora.app.productVariant.util.ProductVariant;
import vendora.app.productVariant.util.ProductVariantRepository;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class AddToCart {

    private final CartRepository cartRepository;
    private final CustomerRepository customerRepository;
    private final ProductVariantRepository productVariantRepository;

    @Transactional
    public CartResponse execute(CartRequest request) {

        ProductVariant productVariant = fetchProductVariant(request.productVariantId());

        Customer customer = fetchCustomer(request.customerId());

        validateProductVariant(productVariant);

        Cart cart = customer.getCart();

        if (cart == null) {
            cart = new Cart();
            cart.setCustomer(customer);
            customer.setCart(cart);
        }

        CartItem cartItem = cart.getCartItems().stream()
                .filter(item -> item.getProductVariant().getId()
                        .equals(productVariant.getId()))
                .findFirst()
                .orElse(null);

        int newQuantity = cartItem == null
                ? 1
                : cartItem.getQuantity() + 1;

        validateStock(productVariant, newQuantity);

        if (cartItem == null) {
            cartItem = new CartItem();
            cartItem.setProductVariant(productVariant);
            cartItem.setQuantity(1);
            cartItem.setCart(cart);

            cart.getCartItems().add(cartItem);
        } else {
            cartItem.setQuantity(newQuantity);
        }

        cart.setTotalQuantity(totalQuantity(cart));
        cart.setTotalPrice(totalPrice(cart));

        return CartResponse.toCartResponse(cartRepository.save(cart));
    }

    private ProductVariant fetchProductVariant(Long productVariantId) {
        if (productVariantId == null) {
            throw new BadRequestException("ProductVariant ID can't be null");
        }

        return ServiceUtil.findOrThrow(
                productVariantRepository, productVariantId, "ProductVariant");
    }

    private Customer fetchCustomer(Long customerId) {
        if (customerId == null) {
            throw new BadRequestException("Customer ID can't be null");
        }

        return ServiceUtil.findOrThrow(
                customerRepository, customerId, "Customer");
    }

    private void validateProductVariant(ProductVariant productVariant) {
        if (!productVariant.isActive()) {
            throw new BadRequestException("Product variant is unavailable");
        }
    }

    private void validateStock(ProductVariant productVariant, int quantity) {
        if (productVariant.getStock() < quantity) {
            throw new BadRequestException(
                    "Insufficient stock. Available quantity: "
                            + productVariant.getStock());
        }
    }

    private int totalQuantity(Cart cart) {
        if (cart == null) {
            throw new BadRequestException("Cart can't be null");
        }

        return cart.getCartItems().stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }

    private BigDecimal totalPrice(Cart cart) {
        if (cart == null) {
            throw new BadRequestException("Cart can't be null");
        }

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem cartItem : cart.getCartItems()) {
            total = total.add(
                    cartItem.getProductVariant().getPrice()
                            .multiply(BigDecimal.valueOf(cartItem.getQuantity())));
        }

        return total;
    }
}
