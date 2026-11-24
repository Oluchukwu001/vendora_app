package vendora.app.storeOwner.dtos;

public record StoreOwnerRequest(
                String email,
                String password,
                String businessRegistrationNumber,
                String firstName,
                String lastName,
                String country,
                String state,
                String LGA,
                String town,
                String zipcode,
                String stateOfOrigin

) {

}
