package vendora.app.storeMembership.dtos;


import java.time.LocalDate;

import vendora.app.store.eums.StoreRole;
import vendora.app.storeMembership.util.StoreMembership;

public record StoreMemberShipResponse(
        Long id,
        String firstName,
        String middleName,
        String lastName,
        String state,
        String town,
        String zipcode,
        String country,
        String phoneNumber,
        String email,
        String LGA,
        String stateOfOrigin,
        LocalDate dateOfBirthdate,
        Long storeId,
        StoreRole role
    ) {
    public static StoreMemberShipResponse toStoreMemberShipResponse(StoreMembership storeMembership) {
        return new StoreMemberShipResponse(storeMembership.getId(), storeMembership.getFirstName(),
                storeMembership.getMiddleName(), storeMembership.getLastName(), storeMembership.getAddress().getState(),
                storeMembership.getAddress().getTown(), storeMembership.getAddress().getZipcode(),
                storeMembership.getAddress().getCountry(), storeMembership.getPhoneNumber(),
                storeMembership.getUser().getEmail(), storeMembership.getAddress().getLGA(),
                storeMembership.getAddress().getStateOfOrigin(), storeMembership.getDateOfBirth(),storeMembership.getStore().getId(),storeMembership.getStoreRole());
    }

}
