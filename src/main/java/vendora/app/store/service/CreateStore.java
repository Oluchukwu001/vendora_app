package vendora.app.store.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.address.util.Address;
import vendora.app.exception.BadRequestException;
import vendora.app.store.dtos.StoreRequest;
import vendora.app.store.dtos.StoreResponse;
import vendora.app.store.util.Store;
import vendora.app.store.util.StoreRepository;
import vendora.app.storeOwner.util.StoreOwner;
import vendora.app.storeOwner.util.StoreOwnerRepository;
import vendora.app.util.ServiceUtil;
import vendora.app.util.ValidationUtil;

@Service
@RequiredArgsConstructor
public class CreateStore {
    private final StoreRepository storeRepository;
    private final StoreOwnerRepository storeOwnerRepository;
    @Transactional 
    public StoreResponse execute(StoreRequest request) {
        if(request.storeOwnerId() == null || request.storeOwnerId()<1){
            throw new BadRequestException("Store owner ID must be postive");
        }
        validateStoreRequest(request);
        StoreOwner storeOwner = fetchStoreOwner(request.storeOwnerId());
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
        store.setStoreOwner(storeOwner);
        return StoreResponse.storeResponseToDto(storeRepository.save(store));
    }

    private StoreOwner fetchStoreOwner(Long storeOwnerId){
        return ServiceUtil.findOrThrow(storeOwnerRepository, storeOwnerId, "StoreOwner");
    }

    private void validateStoreRequest(StoreRequest request) {
        ValidationUtil.requirePositive(request.storeOwnerId(), "");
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
