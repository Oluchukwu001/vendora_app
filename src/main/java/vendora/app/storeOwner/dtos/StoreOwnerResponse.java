package vendora.app.storeOwner.dtos;

import java.time.LocalDate;

import vendora.app.store.eums.StoreRole;
import vendora.app.storeOwner.util.StoreOwner;

public record StoreOwnerResponse(
                Long id,
                String email,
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
                LocalDate dateofBirth,
                StoreRole role
        ) {
        public static StoreOwnerResponse toStoreOwnerResponse(StoreOwner storeOwner) {
                return new StoreOwnerResponse(storeOwner.getId(), storeOwner.getUser().getEmail(),
                                storeOwner.getPhoneNumber(),
                                storeOwner.getBusinessRegistrationNumber(), storeOwner.getFirstName(),
                                storeOwner.getLastName(), storeOwner.getMiddleName(),
                                storeOwner.getAddress().getCountry(),
                                storeOwner.getAddress().getState(), storeOwner.getAddress().getLGA(),
                                storeOwner.getAddress().getTown(), storeOwner.getAddress().getZipcode(),
                                storeOwner.getAddress().getStateOfOrigin(),storeOwner.getDateOfBirth(),storeOwner.getRole());
        }

}
