package vendora.app.storeMembership.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.address.util.Address;
import vendora.app.exception.BadRequestException;
import vendora.app.store.util.Store;
import vendora.app.store.util.StoreRepository;
import vendora.app.storeMembership.dtos.StoreMemberShipRequest;
import vendora.app.storeMembership.dtos.StoreMemberShipResponse;
import vendora.app.storeMembership.util.StoreMemberShipRepository;
import vendora.app.storeMembership.util.StoreMembership;
import vendora.app.user.util.User;
import vendora.app.util.ServiceUtil;
import vendora.app.util.ValidationUtil;

@Service
@RequiredArgsConstructor
public class CreateStoreMemberShip {
    private final StoreMemberShipRepository storeMemberShipRepository;
    private final StoreRepository storeRepository;

    @Transactional
    public StoreMemberShipResponse execute(StoreMemberShipRequest request) {
        if (request.dateOfBirth() == null) {
            throw new BadRequestException("Date of birth is required");
        }
        validateStoreMemberShipRequest(request);
        Store store = fetchStore(request.StoreId());
        Address address = createAddress(request);
        User user = createUser(request);
        StoreMembership storeMembership = createStoreMembership(request);
        storeMembership.setStore(store);
        storeMembership.setAddress(address);
        storeMembership.setUser(user);
        return StoreMemberShipResponse.toStoreMemberShipResponse(storeMemberShipRepository.save(storeMembership));

    }

    private StoreMembership createStoreMembership(StoreMemberShipRequest request) {
        StoreMembership storeMembership = new StoreMembership();
        storeMembership.setDateOfBirth(request.dateOfBirth());
        storeMembership.setFirstName(request.firstName());
        storeMembership.setLastName(request.lastName());
        storeMembership.setMiddleName(request.middleName());
        storeMembership.setPhoneNumber(request.phoneNumber());
        storeMembership.setStoreRole(request.role());
        return storeMembership;
    }

    private Address createAddress(StoreMemberShipRequest request) {
        Address address = new Address();
        address.setCountry(request.country());
        address.setLGA(request.LGA());
        address.setState(request.state());
        address.setStateOfOrigin(request.stateOfOrigin());
        address.setTown(request.town());
        address.setZipcode(request.zipcode());
        return address;
    }

    private User createUser(StoreMemberShipRequest request) {
        User user = new User();
        user.setEmail(request.email());
        user.setPassword(request.password());
        return user;
    }

    private void validateStoreMemberShipRequest(StoreMemberShipRequest request) {
        ValidationUtil.requireNonBlank(request.LGA(), "Local government area required");
        ValidationUtil.requireNonBlank(request.country(), "Country required");
        ValidationUtil.requireNonBlank(request.email(), "Email required");
        ValidationUtil.requireValidEmail(request.email(), "Enter a valid email");
        ValidationUtil.requireNonBlank(request.firstName(), "First name required");
        ValidationUtil.requireNonBlank(request.lastName(), "Last name required");
        ValidationUtil.requireNonBlank(request.password(), "Password required");
        ValidationUtil.requireNonBlank(request.phoneNumber(), "Phone number required");
        ValidationUtil.requireNonBlank(request.state(), "State required");
        ValidationUtil.requireNonBlank(request.stateOfOrigin(), "State of origin required");
        ValidationUtil.requireNonBlank(request.town(), "Town required");
        ValidationUtil.requireNonBlank(request.zipcode(), "Zipcode required");
        ValidationUtil.requirePositive(request.StoreId(), "Store ID must be positive");
    }

    private Store fetchStore(Long storeId) {
        return ServiceUtil.findOrThrow(storeRepository, storeId, "Store");
    }
}
