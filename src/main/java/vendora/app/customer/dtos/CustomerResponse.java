package vendora.app.customer.dtos;

import jakarta.validation.constraints.Email;
import vendora.app.customer.util.Customer;

public record CustomerResponse(
        String firstName,
        String lastName,
        String middleName,
        String phoneNumber,
        @Email String email,
        String country,
        String state,
        String LGA,
        String town,
        String zipcode,
        String stateofOrigin) {

    public static CustomerResponse toCustomerResponse(Customer customer) {
        return new CustomerResponse(customer.getFirstName(), customer.getLastName(), customer.getMiddleName(),
                customer.getPhoneNumber(), customer.getUser().getEmail(), customer.getAddress().getCountry(),
                customer.getAddress().getState(), customer.getAddress().getLGA(), customer.getAddress().getTown(),
                customer.getAddress().getZipcode(), customer.getAddress().getStateOfOrigin());
    }

}
