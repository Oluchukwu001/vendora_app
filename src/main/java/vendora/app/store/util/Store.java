package vendora.app.store.util;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vendora.app.address.util.Address;
import vendora.app.product.util.Product;
import vendora.app.storeMembership.util.StoreMembership;
import vendora.app.util.BaseEntity;

@Entity
@Table(name = "store")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Store extends BaseEntity {
    @Column(nullable = false)
    private String name;

    @OneToOne (cascade = CascadeType.ALL,orphanRemoval = true)
    @JoinColumn (name = "store_address_id")
    private Address address;

    @Column(unique = true)
    private String email;

    @Column (unique = true)
    private String phoneNumber;

    @OneToMany(mappedBy = "store")
    private List<Product> products = new ArrayList<>();

    @OneToMany(mappedBy = "store")
    private List<StoreMembership> storeMemberships = new ArrayList<>();

}
