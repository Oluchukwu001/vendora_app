package vendora.app.store.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


public record StoreRequest(
        @NotBlank String name,
        @Email String email,
        @NotBlank String phoneNumber,
        @NotBlank String country,
        @NotBlank String state,
        @NotBlank String LGA,
        @NotBlank String town,
        @NotBlank String zipcode,
        @NotBlank String stateOfOrigin,
        Long storeOwnerId
) {

}
