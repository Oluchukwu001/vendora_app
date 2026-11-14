package vendora.app.store.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.address.util.Address;
import vendora.app.store.dtos.StoreRequest;
import vendora.app.store.dtos.StoreResponse;
import vendora.app.store.util.Store;
import vendora.app.store.util.StoreRepository;
import vendora.app.util.ServiceUtil;
import vendora.app.util.ValidationUtil;

@Service
@RequiredArgsConstructor
public class CreateStore {
    private final StoreRepository storeRepository;
    @Transactional 
    public StoreResponse execute(StoreRequest request) {
        validateStoreRequest(request);
        Address address = new Address();
        address.setCountry(request.country());
        address.setLGA(request.LGA());
        address.setState(request.state());
        address.setTown(request.town());
        ServiceUtil.setIfPresent(request.zipcode(), address::setZipcode);
        Store store = new Store();
        store.setEmail(request.email());
        store.setName(request.name());
        store.setPhoneNumber(request.phoneNumber());
        store.setAddress(address);
        return StoreResponse.storeResponseToDto(storeRepository.save(store));
    }

    private void validateStoreRequest(StoreRequest request) {
        ValidationUtil.requireNonBlank(request.LGA(), "LGA required");
        ValidationUtil.requireNonBlank(request.country(), "Country required");
        ValidationUtil.requireNonBlank(request.email(), "Email required");
        ValidationUtil.requireValidEmail(request.email(), "Enter a valid email");
        ValidationUtil.requireNonBlank(request.name(), "Store name required");
        ValidationUtil.requireNonBlank(request.phoneNumber(), "Phone number required");
        ValidationUtil.requireNonBlank(request.state(), "State required");
        ValidationUtil.requireNonBlank(request.town(), "Town required");
    }
}
