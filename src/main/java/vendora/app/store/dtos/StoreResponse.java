package vendora.app.store.dtos;

import vendora.app.store.util.Store;

public record StoreResponse(
        Long id,
        String name,
        String email,
        String phoneNumber,
        String country,
        String state,
        String LGA,
        String town,
        String zipcode,
        String stateOfOrigin,
        Long storeOwnerId) {

    public static StoreResponse storeResponseToDto(Store store) {
        return new StoreResponse(store.getId(), store.getName(), store.getEmail(), store.getPhoneNumber(),
                store.getAddress().getCountry(), store.getAddress().getState(), store.getAddress().getLGA(),
                store.getAddress().getTown(), store.getAddress().getZipcode(), store.getAddress().getStateOfOrigin(),
                store.getStoreOwner().getId());
    }

}
