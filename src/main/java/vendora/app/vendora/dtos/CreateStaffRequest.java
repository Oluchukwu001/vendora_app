package vendora.app.vendora.dtos;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import vendora.app.vendora.enums.PlatformRole;

public record CreateStaffRequest(
        @NotBlank String firstName,
        @NotBlank String lastName,
        String middleName,
        @NotBlank String phoneNumber,
        String country,
        String state,
        String LGA,
        String town,
        String zipcode,
        String stateOfOrigin,
        @NotBlank @Size(min = 8) String password,
        @NotBlank @Email String email,
        @NotNull PlatformRole role,
        @NotBlank String jobTitle,
        @NotNull @Past LocalDate dateOfBirth) {
}