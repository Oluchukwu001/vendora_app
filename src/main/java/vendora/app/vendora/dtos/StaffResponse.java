package vendora.app.vendora.dtos;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import vendora.app.vendora.enums.PlatformRole;
import vendora.app.vendora.util.VendoraStaff;

public record StaffResponse(
        Long id,
        String firstName,
        String lastName,
        String middleName,
        String phoneNumber,
        String country,
        String state,
        String LGA,
        String town,
        String zipcode,
        String stateofOrigin,
        @Email String email,
        PlatformRole role,
        String jobTitle,
        LocalDate dateofBirth) {
    public static StaffResponse toVendoraStaff(VendoraStaff vendoraStaff) {
        return new StaffResponse(vendoraStaff.getId(),vendoraStaff.getFirstName(), vendoraStaff.getLastName(), vendoraStaff.getMiddleName(),
                vendoraStaff.getPhoneNumber(), vendoraStaff.getAddress().getCountry(),
                vendoraStaff.getAddress().getState(), vendoraStaff.getAddress().getLGA(),
                vendoraStaff.getAddress().getTown(), vendoraStaff.getAddress().getZipcode(),
                vendoraStaff.getAddress().getStateOfOrigin(), vendoraStaff.getUser().getEmail(),
                vendoraStaff.getPlatformRole(), vendoraStaff.getJobTitle(), vendoraStaff.getDateOfBirth());
    }
}
