package vendora.app.store.service;

import org.springframework.data.jpa.domain.Specification;
import vendora.app.store.util.Store;

public class StoreSpecification {

    public static Specification<Store> hasName(String name) {
        if (name == null || name.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.get("name")),
                "%" + name.toLowerCase() + "%");
    }

    public static Specification<Store> hasState(String state) {
        if (state == null || state.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.get("address").get("state")),
                "%" + state.toLowerCase() + "%");
    }

    public static Specification<Store> hasCountry(String country) {
        if (country == null || country.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.get("address").get("country")),
                "%" + country.toLowerCase() + "%");
    }

    public static Specification<Store> hasPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.equal(root.get("phoneNumber"), phoneNumber);
    }

    public static Specification<Store> hasTown(String town) {
        if (town == null || town.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.get("address").get("town")),
                "%" + town.toLowerCase() + "%");
    }

    public static Specification<Store> hasZipCode(String zipcode) {
        if (zipcode == null || zipcode.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.get("address").get("zipCode")),
                "%" + zipcode.toLowerCase() + "%");
    }

    public static Specification<Store> hasLGA(String lga) {
        if (lga == null || lga.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.get("address").get("LGA")),
                "%" + lga.toLowerCase() + "%");
    }

    public static Specification<Store> hasEmail(String email) {
        if (email == null || email.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.get("email")),
                "%" + email.toLowerCase() + "%");
    }
}
