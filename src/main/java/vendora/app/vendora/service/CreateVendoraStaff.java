package vendora.app.vendora.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.vendora.dtos.CreateStaffRequest;
import vendora.app.vendora.dtos.StaffResponse;
import vendora.app.vendora.util.VendoraStaff;
import vendora.app.vendora.util.VendoraStaffRepository;
import vendora.app.address.util.Address;
import vendora.app.exception.BadRequestException;
import vendora.app.user.util.User;
import vendora.app.user.util.UserRepository;
import vendora.app.util.ValidationUtil;

@Service
@RequiredArgsConstructor
public class CreateVendoraStaff {

    private final UserRepository userRepository;
    private final VendoraStaffRepository vendoraStaffRepository;

    @Transactional
    public StaffResponse execute(CreateStaffRequest request) {

        validateVendoraStaffRequest(request);

        if (userRepository.existsByEmail(request.email())) {
            throw new BadRequestException("Email already exists");
        }

        if (vendoraStaffRepository.existsByPhoneNumber(request.phoneNumber())) {
            throw new BadRequestException("Phone number already exists");
        }

        User user = createUser(request);

        user = userRepository.save(user);

        Address address = createAddress(request);

        VendoraStaff staff = createStaff(request, user, address);

        VendoraStaff savedStaff = vendoraStaffRepository.save(staff);

        return StaffResponse.toVendoraStaff(savedStaff);
    }

    private User createUser(CreateStaffRequest request) {

        User user = new User();

        user.setEmail(request.email());
        user.setPassword(request.password());

        return user;
    }

    private Address createAddress(CreateStaffRequest request) {

        Address address = new Address();

        address.setCountry(request.country());
        address.setState(request.state());
        address.setLGA(request.LGA());
        address.setTown(request.town());
        address.setZipcode(request.zipcode());
        address.setStateOfOrigin(request.stateOfOrigin());

        return address;
    }

    private VendoraStaff createStaff(CreateStaffRequest request, User user, Address address) {

        VendoraStaff staff = new VendoraStaff();

        staff.setFirstName(request.firstName());
        staff.setLastName(request.lastName());
        staff.setMiddleName(request.middleName());
        staff.setPhoneNumber(request.phoneNumber());
        staff.setPlatformRole(request.role());
        staff.setJobTitle(request.jobTitle());
        staff.setDateOfBirth(request.dateOfBirth());

        staff.setUser(user);
        staff.setAddress(address);

        return staff;
    }

    private void validateVendoraStaffRequest(CreateStaffRequest request) {

        if (request == null) {
            throw new BadRequestException("Staff request cannot be empty");
        }

        // Personal information
        ValidationUtil.requireNonBlank(request.firstName(), "First name is required");
        ValidationUtil.requireNonBlank(request.lastName(), "Last name is required");
        ValidationUtil.requireNonBlank(request.phoneNumber(), "Phone number is required");

        // Address information
        ValidationUtil.requireNonBlank(request.country(), "Country is required");
        ValidationUtil.requireNonBlank(request.state(), "State is required");
        ValidationUtil.requireNonBlank(request.LGA(), "LGA is required");
        ValidationUtil.requireNonBlank(request.town(), "Town is required");
        ValidationUtil.requireNonBlank(request.zipcode(), "Zipcode is required");
        ValidationUtil.requireNonBlank(request.stateOfOrigin(), "State of origin is required");

        // Account information
        ValidationUtil.requireNonBlank(request.email(), "Email is required");
        ValidationUtil.requireValidEmail(request.email(), "Enter a valid email");

        ValidationUtil.requireNonBlank(request.password(), "Password is required");

        if (request.password().length() < 8) {
            throw new BadRequestException("Password must contain at least 8 characters");
        }

        // Employment information
        if (request.role() == null) {
            throw new BadRequestException("Staff role is required");
        }

        ValidationUtil.requireNonBlank(request.jobTitle(), "Job title is required");

        // Date of birth
        if (request.dateOfBirth() == null) {
            throw new BadRequestException("Date of birth is required");
        }

        if (!request.dateOfBirth().isBefore(LocalDate.now())) {
            throw new BadRequestException("Date of birth must be in the past");
        }
    }
}