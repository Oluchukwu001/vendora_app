package vendora.app.storeMembership.dtos;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import vendora.app.store.eums.StoreRole;

public record StoreMemberShipRequest(
        Long StoreId,
        @NotBlank String firstName,
        String middleName,
        @NotBlank String lastName,
        @NotBlank String state,
        @NotBlank String town,
        @NotBlank String zipcode,
        @NotBlank String country,
        @NotBlank String phoneNumber,
        @NotBlank @Email String email,
        @NotBlank String LGA,
        @NotBlank String stateOfOrigin,
        @NotBlank String password,
        @NotNull LocalDate dateOfBirth,
        @NotNull StoreRole role) {

}
