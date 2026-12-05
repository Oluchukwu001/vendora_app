
package vendora.app.customer.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.customer.dtos.CustomerRequest;
import vendora.app.customer.dtos.CustomerResponse;
import vendora.app.customer.util.Customer;
import vendora.app.customer.util.CustomerRepository;
import vendora.app.exception.BadRequestException;
import vendora.app.user.util.UserRepository;
import vendora.app.util.ServiceUtil;
import vendora.app.util.ValidationUtil;

@Service
@RequiredArgsConstructor
public class UpdateCustomer {

    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;

    @Transactional
    public CustomerResponse execute(Long customerId, CustomerRequest request) {

        validateCustomerDetails(request);

        Customer customer = fetchCustomer(customerId);

        // Validate email uniqueness
        if (!customer.getUser().getEmail().equalsIgnoreCase(request.email())
                && userRepository.existsByEmail(request.email())) {
            throw new BadRequestException("Email already exists");
        }

        // Validate phone number uniqueness
        if (!customer.getPhoneNumber().equals(request.phoneNumber())
                && customerRepository.existsByPhoneNumber(request.phoneNumber())) {
            throw new BadRequestException("Phone number already exists");
        }

        // Update User
        ServiceUtil.setIfPresent(request.email(), customer.getUser()::setEmail);

        // Update Customer
        ServiceUtil.setIfPresent(request.firstName(), customer::setFirstName);
        ServiceUtil.setIfPresent(request.lastName(), customer::setLastName);
        ServiceUtil.setIfPresent(request.middleName(), customer::setMiddleName);
        ServiceUtil.setIfPresent(request.phoneNumber(), customer::setPhoneNumber);

        // Update Address
        ServiceUtil.setIfPresent(request.country(), customer.getAddress()::setCountry);
        ServiceUtil.setIfPresent(request.state(), customer.getAddress()::setState);
        ServiceUtil.setIfPresent(request.LGA(), customer.getAddress()::setLGA);
        ServiceUtil.setIfPresent(request.town(), customer.getAddress()::setTown);
        ServiceUtil.setIfPresent(request.zipcode(), customer.getAddress()::setZipcode);
        ServiceUtil.setIfPresent(request.stateofOrigin(), customer.getAddress()::setStateOfOrigin);

        return CustomerResponse.toCustomerResponse(
                customerRepository.save(customer));
    }

    private Customer fetchCustomer(Long id) {
        return ServiceUtil.findOrThrow(customerRepository, id, "Customer");
    }

    private void validateCustomerDetails(CustomerRequest request) {

        ValidationUtil.requireNonBlank(request.email(), "Email required");
        ValidationUtil.requireValidEmail(request.email(), "Enter a valid email");
        ValidationUtil.requireNonBlank(request.phoneNumber(), "Phone number required");
    }
}
