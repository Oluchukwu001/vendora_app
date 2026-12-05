package vendora.app.customer.util;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;

public class CustomerSpecification {

    public static Specification<Customer> hasFirstName(String firstName) {
        if (firstName == null || firstName.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.get("firstName")),
                "%" + firstName.toLowerCase() + "%");
    }

    public static Specification<Customer> hasLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.get("lastName")),
                "%" + lastName.toLowerCase() + "%");
    }

    public static Specification<Customer> hasPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                root.get("phoneNumber"),
                "%" + phoneNumber + "%");
    }

    public static Specification<Customer> hasEmail(String email) {
        if (email == null || email.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> {
            Join<Object, Object> user = root.join("user", JoinType.LEFT);

            return cb.like(
                    cb.lower(user.get("email")),
                    "%" + email.toLowerCase() + "%");
        };
    }

    public static Specification<Customer> hasCountry(String country) {
        if (country == null || country.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> {
            Join<Object, Object> address = root.join("address", JoinType.LEFT);

            return cb.like(
                    cb.lower(address.get("country")),
                    "%" + country.toLowerCase() + "%");
        };
    }

    public static Specification<Customer> hasState(String state) {
        if (state == null || state.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> {
            Join<Object, Object> address = root.join("address", JoinType.LEFT);

            return cb.like(
                    cb.lower(address.get("state")),
                    "%" + state.toLowerCase() + "%");
        };
    }

    public static Specification<Customer> hasLGA(String lga) {
        if (lga == null || lga.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> {
            Join<Object, Object> address = root.join("address", JoinType.LEFT);

            return cb.like(
                    cb.lower(address.get("LGA")),
                    "%" + lga.toLowerCase() + "%");
        };
    }

    public static Specification<Customer> hasTown(String town) {
        if (town == null || town.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> {
            Join<Object, Object> address = root.join("address", JoinType.LEFT);

            return cb.like(
                    cb.lower(address.get("town")),
                    "%" + town.toLowerCase() + "%");
        };
    }

    public static Specification<Customer> hasActive(Boolean active) {
        if (active == null) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.equal(root.get("active"), active);
    }

    public static Specification<Customer> isNotDeleted() {
        return (root, query, cb) -> cb.isFalse(root.get("deleted"));
    }

}
