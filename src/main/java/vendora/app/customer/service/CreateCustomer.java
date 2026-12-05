package vendora.app.customer.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.address.util.Address;
import vendora.app.cart.util.Cart;
import vendora.app.customer.dtos.CustomerRequest;
import vendora.app.customer.dtos.CustomerResponse;
import vendora.app.customer.util.Customer;
import vendora.app.customer.util.CustomerRepository;
import vendora.app.user.util.User;
import vendora.app.user.util.UserRepository;
import vendora.app.util.ValidationUtil;

@Service
@RequiredArgsConstructor
public class CreateCustomer {

    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;

    @Transactional
    public CustomerResponse execute(CustomerRequest request) {

        // 1. Validate customer details
        validateCustomerDetails(request);

        // 2. Check duplicate email
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already exists");
        }

        // 3. Check duplicate phone number
        if (customerRepository.existsByPhoneNumber(request.phoneNumber())) {
            throw new IllegalArgumentException("Phone number already exists");
        }

        // 4. Create User
        User user = new User();
        user.setEmail(request.email());
        user.setPassword(request.password());

        userRepository.save(user);

        // 5. Create Address
        Address address = new Address();
        address.setCountry(request.country());
        address.setState(request.state());
        address.setLGA(request.LGA());
        address.setTown(request.town());
        address.setZipcode(request.zipcode());
        address.setStateOfOrigin(request.stateofOrigin());

        // 6. Create Cart
        Cart cart = new Cart();

        // 7. Create Customer
        Customer customer = new Customer();
        customer.setUser(user);
        customer.setFirstName(request.firstName());
        customer.setLastName(request.lastName());
        customer.setMiddleName(request.middleName());
        customer.setPhoneNumber(request.phoneNumber());
        customer.setAddress(address);
        customer.setCart(cart);
        customer.setActive(true);

        // 8. Save Customer
        Customer savedCustomer = customerRepository.save(customer);

        // 9. Return CustomerResponse
        return CustomerResponse.toCustomerResponse(savedCustomer);
    }

    private void validateCustomerDetails(CustomerRequest request) {

        ValidationUtil.requireNonBlank(request.LGA(), "LGA required");
        ValidationUtil.requireNonBlank(request.country(), "Country required");
        ValidationUtil.requireNonBlank(request.state(), "State required");

        ValidationUtil.requireNonBlank(request.email(), "Email required");
        ValidationUtil.requireValidEmail(request.email(), "Enter a valid email");

        ValidationUtil.requireNonBlank(request.stateofOrigin(), "State of origin required");
        ValidationUtil.requireNonBlank(request.town(), "Town required");

        ValidationUtil.requireNonBlank(request.firstName(), "First name required");
        ValidationUtil.requireNonBlank(request.lastName(), "Last name required");

        ValidationUtil.requireNonBlank(request.password(), "Password required");
        ValidationUtil.requireNonBlank(request.phoneNumber(), "Phone number required");
        ValidationUtil.requireNonBlank(request.zipcode(), "Zipcode required");
    }
}