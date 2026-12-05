package vendora.app.customer.dtos;

import jakarta.validation.constraints.Email;

public record CustomerRequest(
        String firstName,
        String lastName,
        String middleName,
        String phoneNumber,
        @Email String email,
        String country,
        String state,
        String LGA,
        String town,
        String zipcode,
        String stateofOrigin,
        String password
    ) {

}
