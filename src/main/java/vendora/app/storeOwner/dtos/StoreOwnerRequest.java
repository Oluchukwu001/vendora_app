package vendora.app.storeOwner.dtos;

import java.time.LocalDate;

import vendora.app.store.eums.StoreRole;

public record StoreOwnerRequest(
                String email,
                String password,
                String phoneNumber,
                String businessRegistrationNumber,
                String firstName,
                String lastName,
                String middleName,
                String country,
                String state,
                String LGA,
                String town,
                String zipcode,
                String stateOfOrigin,
                LocalDate dateOfBirth,
                StoreRole role

) {

}
