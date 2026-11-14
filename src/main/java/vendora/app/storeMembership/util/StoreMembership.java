package vendora.app.storeMembership.util;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import vendora.app.store.eums.StoreRole;
import vendora.app.store.util.Store;
import vendora.app.user.util.User;
import vendora.app.util.BaseEntity;

@Entity
@Table(name = "store_memberships", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "user_id", "store_id" })
})
@Getter
@Setter
@NoArgsConstructor
public class StoreMembership extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StoreRole storeRole;

    @Column(nullable = false)
    private boolean active = true;
}