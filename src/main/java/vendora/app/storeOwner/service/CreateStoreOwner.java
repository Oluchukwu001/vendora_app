package vendora.app.storeOwner.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.address.util.Address;
import vendora.app.exception.BadRequestException;
import vendora.app.storeOwner.dtos.StoreOwnerRequest;
import vendora.app.storeOwner.dtos.StoreOwnerResponse;
import vendora.app.storeOwner.util.StoreOwner;
import vendora.app.storeOwner.util.StoreOwnerRepository;
import vendora.app.user.util.User;
import vendora.app.util.ValidationUtil;

@Service
@RequiredArgsConstructor
public class CreateStoreOwner {
    private final StoreOwnerRepository storeOwnerRepository;

    @Transactional
    public StoreOwnerResponse execute(StoreOwnerRequest request) {
        if (request.dateOfBirth() == null) {
            throw new BadRequestException("Date of birth is required");
        }
        validateStoreOwnerData(request);
        User user = creatUser(request);
        Address address = creatAddress(request);
        StoreOwner storeOwner = createStoreOwner(request);
        storeOwner.setAddress(address);
        storeOwner.setUser(user);
        return StoreOwnerResponse.toStoreOwnerResponse(storeOwnerRepository.save(storeOwner));

    }

    private User creatUser(StoreOwnerRequest request) {
        return new User(request.email(), request.password(), true);
    }

    private StoreOwner createStoreOwner(StoreOwnerRequest request) {
        StoreOwner storeOwner = new StoreOwner();
        storeOwner.setBusinessRegistrationNumber(request.businessRegistrationNumber());
        storeOwner.setFirstName(request.firstName());
        storeOwner.setLastname(request.lastName());
        storeOwner.setMiddleName(request.middleName());
        storeOwner.setPhoneNumber(request.phoneNumber());
        storeOwner.setDateOfBirth(request.dateOfBirth());
        if (request.role() != null) {
            storeOwner.setRole(request.role());
        }
        return storeOwner;
    }

    private Address creatAddress(StoreOwnerRequest request) {
        return new Address(request.country(), request.state(), request.LGA(), request.town(), request.zipcode(),
                request.stateOfOrigin());
    }

    private void validateStoreOwnerData(StoreOwnerRequest request) {
        ValidationUtil.requireNonBlank(request.firstName(), "First name required");
        ValidationUtil.requireNonBlank(request.lastName(), "Last name required");
        ValidationUtil.requireNonBlank(request.phoneNumber(), "phone number required");
        ValidationUtil.requireNonBlank(request.businessRegistrationNumber(), "BusinessRegistrationNumber required");
        ValidationUtil.requireNonBlank(request.email(), "Email required");
        ValidationUtil.requireValidEmail(request.email(), "Enter a valid email");
        ValidationUtil.requireNonBlank(request.password(), "Password required");
        ValidationUtil.requireNonBlank(request.country(), "Country required");
        ValidationUtil.requireNonBlank(request.state(), "State required");
        ValidationUtil.requireNonBlank(request.stateOfOrigin(), "State of origin required");
        ValidationUtil.requireNonBlank(request.town(), "Town required");
        ValidationUtil.requireNonBlank(request.zipcode(), "Zipcode required");
        ValidationUtil.requireNonBlank(request.LGA(), "L.G.A required");

    }
}
