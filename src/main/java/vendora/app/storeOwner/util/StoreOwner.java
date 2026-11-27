package vendora.app.storeOwner.util;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vendora.app.address.util.Address;
import vendora.app.store.eums.StoreRole;
import vendora.app.store.util.Store;
import vendora.app.user.util.User;
import vendora.app.util.BaseEntity;

@Entity
@Table(name = "store_owners")
@Getter
@Setter
@NoArgsConstructor
public class StoreOwner extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY, optional = false, cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "middle_name")
    private String middleName;

    @Column(name = "phone_number", nullable = false)
    private String phoneNumber;

    @Column(name = "last_name", nullable = false)
    private String lastname;

    @Column(name = "date_of_birth", nullable = false)
    @NotNull (message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    private String businessRegistrationNumber;
    @Enumerated (EnumType.STRING)
    private StoreRole role = StoreRole.STORE_OWNER;

    @OneToMany(mappedBy = "storeOwner", fetch = FetchType.LAZY)
    private List<Store> stores = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL, optional = false, orphanRemoval = true)
    @JoinColumn(name = "store_Owner_address_id", nullable = false, updatable = true)
    private Address address;
}