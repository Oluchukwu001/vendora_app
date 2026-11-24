package vendora.app.address.dtos;

public record AddressRequest(
        String country,
        String state,
        String LGA,
        String town,
        String zipcode,
        String stateofOrigin
) {

}
