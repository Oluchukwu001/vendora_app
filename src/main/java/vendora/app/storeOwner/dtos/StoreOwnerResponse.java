package vendora.app.storeOwner.dtos;

import vendora.app.storeOwner.util.StoreOwner;

public record StoreOwnerResponse(
                String email,
                String businessRegistrationNumber,
                String firstName,
                String lastName,
                String country,
                String state,
                String LGA,
                String town,
                String zipcode,
                String stateOfOrigin) {
        public static  StoreOwnerResponse toStoreOwnerResponse(StoreOwner storeOwner) {
                return new StoreOwnerResponse(storeOwner.getUser().getEmail(),
                                storeOwner.getBusinessRegistrationNumber(), storeOwner.getFirstName(),
                                storeOwner.getLastname(), storeOwner.getAddress().getCountry(),
                                storeOwner.getAddress().getState(), storeOwner.getAddress().getLGA(),
                                storeOwner.getAddress().getTown(), storeOwner.getAddress().getZipcode(),
                                storeOwner.getAddress().getStateOfOrigin());
        }

}
