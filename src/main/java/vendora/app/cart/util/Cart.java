package vendora.app.cart.util;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vendora.app.cartItem.util.CartItem;
import vendora.app.customer.util.Customer;
import vendora.app.util.BaseEntity;

@Entity 
@AllArgsConstructor 
@NoArgsConstructor 
@Getter 
@Setter 
public class Cart extends  BaseEntity{
    private int totalQuantity;

    private BigDecimal totalPrice;
    
    @OneToMany (mappedBy = "cart",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<CartItem> CartItems = new ArrayList<>();

    @OneToOne (mappedBy = "cart")
    private Customer customer;
}
