package vendora.app.vendora.util;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.JoinType;
import vendora.app.vendora.enums.PlatformRole;

public class VendoraStaffSpecification {

    private VendoraStaffSpecification() {
    }

    public static Specification<VendoraStaff> hasFirstName(String firstName) {
        if (firstName == null || firstName.isBlank()) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> cb.like(
                cb.lower(root.get("firstName")),
                "%" + firstName.trim().toLowerCase() + "%");
    }

    public static Specification<VendoraStaff> hasLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> cb.like(
                cb.lower(root.get("lastName")),
                "%" + lastName.trim().toLowerCase() + "%");
    }

    public static Specification<VendoraStaff> hasPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> cb.equal(root.get("phoneNumber"), phoneNumber.trim());
    }

    public static Specification<VendoraStaff> hasJobTitle(String jobTitle) {
        if (jobTitle == null || jobTitle.isBlank()) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> cb.like(
                cb.lower(root.get("jobTitle")),
                "%" + jobTitle.trim().toLowerCase() + "%");
    }

    public static Specification<VendoraStaff> hasRole(PlatformRole role) {
        if (role == null) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> cb.equal(root.get("platformRole"), role);
    }

    public static Specification<VendoraStaff> hasEmail(String email) {
        if (email == null || email.isBlank()) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> cb.equal(
                cb.lower(root.join("user").get("email")),
                email.trim().toLowerCase());
    }

    public static Specification<VendoraStaff> hasState(String state) {
        if (state == null || state.isBlank()) {
            return Specification.unrestricted();
        }
        return (root, query, cb) -> cb.equal(
                cb.lower(root.join("address", JoinType.LEFT).get("state")),
                state.trim().toLowerCase());
    }

    public static Specification<VendoraStaff> fetchUser() {
        return (root, query, cb) -> {
            if (query.getResultType() != Long.class && query.getResultType() != long.class) {
                root.fetch("user");
            }
            return cb.conjunction();
        };
    }
}