package vendora.app.address.dtos;

import vendora.app.address.util.Address;

public record AddressResponse(
    String country,
    String state,
    String LGA,
    String town,
    String zipcode,
    String stateOfOrigin
) {
    public AddressResponse addressToDTo(Address address){
        return new AddressResponse(address.getCountry(), address.getState(), address.getLGA(), address.getTown(), address.getZipcode(),address.getStateOfOrigin());
    }
}
