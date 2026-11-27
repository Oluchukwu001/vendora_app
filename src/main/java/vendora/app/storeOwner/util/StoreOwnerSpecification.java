package vendora.app.storeOwner.util;

import org.springframework.data.jpa.domain.Specification;

public class StoreOwnerSpecification {
    public static Specification<StoreOwner> hasLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> {
            return cb.like(cb.lower(root.get("lastName")), "%" + lastName.toLowerCase() + "%");
        };
    }

    public static Specification<StoreOwner> hasFirstName(String firstName) {
        if (firstName == null || firstName.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.get("firstName")),
                "%" + firstName.toLowerCase() + "%");
    }

    public static Specification<StoreOwner> hasMiddleName(String middleName) {
        if (middleName == null || middleName.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.get("firstName")),
                "%" + middleName.toLowerCase() + "%");
    }

    public static Specification<StoreOwner> hasState(String state) {
        if (state == null || state.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.get("address").get("state")),
                "%" + state.toLowerCase() + "%");
    }
}
