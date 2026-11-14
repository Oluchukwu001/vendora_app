package vendora.app.storeOwner.util;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vendora.app.user.util.User;
import vendora.app.util.BaseEntity;

@Entity
@Table(name = "store_owners")
@Getter
@Setter
@NoArgsConstructor
public class StoreOwner extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    private String businessRegistrationNumber;
}