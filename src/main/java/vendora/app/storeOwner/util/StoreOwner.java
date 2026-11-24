package vendora.app.storeOwner.util;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vendora.app.address.util.Address;
import vendora.app.store.util.Store;
import vendora.app.user.util.User;
import vendora.app.util.BaseEntity;

@Entity
@Table(name = "store_owners")
@Getter
@Setter
@NoArgsConstructor
public class StoreOwner extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY, optional = false,cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastname;

    private String businessRegistrationNumber;

    @OneToMany(mappedBy = "storeOwner", fetch = FetchType.LAZY)
    private List<Store> stores = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL, optional = false, orphanRemoval = true)
    @JoinColumn(name = "store_Owner_address_id", nullable = false, updatable = true)
    private Address address;
}