package vendora.app.vendora.dtos;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Past;
import vendora.app.vendora.enums.PlatformRole;

public record UpdateStaffRequest(
        String firstName,
        String lastName,
        String middleName,
        String phoneNumber,
        String country,
        String state,
        String LGA,
        String town,
        String zipcode,
        String stateOfOrigin,
        @Email String email,
        PlatformRole role,
        String jobTitle,
        @Past LocalDate dateOfBirth) {
}

