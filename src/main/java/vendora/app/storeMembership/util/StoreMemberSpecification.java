package vendora.app.storeMembership.util;

import java.time.LocalDate;

import org.springframework.data.jpa.domain.Specification;

import vendora.app.store.eums.StoreRole;

public class StoreMemberSpecification {
    public static Specification<StoreMembership> hasFirstName(String firstName) {
        if (firstName == null || firstName.isBlank()) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> (cb.like(cb.lower(root.get("firstName")), "%" + firstName.toLowerCase() + "%"));
    }

    public static Specification<StoreMembership> hasLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> (cb.like(cb.lower(root.get("lastName")), "%" + lastName.toLowerCase() + "%"));
    }

    public static Specification<StoreMembership> hasMiddleName(String middleName) {
        if (middleName == null || middleName.isBlank()) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> (cb.like(cb.lower(root.get("middleName")), "%" + middleName.toLowerCase() + "%"));
    }

    public static Specification<StoreMembership> hasDateOfBirth(
            LocalDate dateOfBirth) {

        if (dateOfBirth == null) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.equal(root.get("dateOfBirth"), dateOfBirth);
    }

    public static Specification<StoreMembership> hasStoreRole(StoreRole storeRole) {

        if (storeRole == null) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.equal(root.get("storeRole"), storeRole);
    }

    public static Specification<StoreMembership> hasCountry(String country) {

        if (country == null || country.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.join("address").get("country")),
                "%" + country.toLowerCase() + "%");
    }

    public static Specification<StoreMembership> hasState(String state) {

        if (state == null || state.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.join("address").get("state")),
                "%" + state.toLowerCase() + "%");
    }

    public static Specification<StoreMembership> hasLGA(String lga) {

        if (lga == null || lga.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.join("address").get("lga")),
                "%" + lga.toLowerCase() + "%");
    }

    public static Specification<StoreMembership> hasTown(String town) {

        if (town == null || town.isBlank()) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.like(
                cb.lower(root.join("address").get("town")),
                "%" + town.toLowerCase() + "%");
    }

    public static Specification<StoreMembership> hasActive(Boolean active) {

        if (active == null) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.equal(root.get("active"), active);
    }

    public static Specification<StoreMembership> hasStoreId(Long storeId) {

        if (storeId == null) {
            return Specification.unrestricted();
        }

        return (root, query, cb) -> cb.equal(root.get("store").get("id"), storeId);
    }
}
