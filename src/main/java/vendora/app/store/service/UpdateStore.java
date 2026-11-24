package vendora.app.store.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.address.util.Address;
import vendora.app.exception.BadRequestException;
import vendora.app.exception.UnauthorizedException;
import vendora.app.store.dtos.StoreRequest;
import vendora.app.store.dtos.StoreResponse;
import vendora.app.store.util.Store;
import vendora.app.store.util.StoreRepository;
import vendora.app.storeOwner.util.StoreOwner;
import vendora.app.util.ServiceUtil;
import vendora.app.util.ValidationUtil;

@Service
@RequiredArgsConstructor
public class UpdateStore {
    private final StoreRepository storeRepository;

    @Transactional
    public StoreResponse execute(Long storeID, StoreRequest request) {
        ValidationUtil.requirePositive(storeID, "Store ID must be positive");
        Store store = fetchStore(storeID);
        Address address = store.getAddress();
        if (address == null) {
            throw new BadRequestException("Store address not found");
        }
        StoreOwner storeOwner = store.getStoreOwner();
        if (storeOwner.getId() != request.storeOwnerId()) {
            throw new UnauthorizedException("Can't update store not belonging to you");
        }
        ServiceUtil.setIfPresent(request.LGA(), address::setLGA);
        ServiceUtil.setIfPresent(request.country(), address::setCountry);
        ServiceUtil.setIfPresent(request.state(), address::setState);
        ServiceUtil.setIfPresent(request.town(), address::setTown);
        ServiceUtil.setIfPresent(request.zipcode(), address::setZipcode);
        ServiceUtil.setIfPresent(request.name(), store::setName);
        ServiceUtil.setIfPresent(request.phoneNumber(), store::setPhoneNumber);
        validateAndSetEmail(request.email(), store);
        store.setAddress(address);
        return StoreResponse.storeResponseToDto(storeRepository.save(store));

    }

    private void validateAndSetEmail(String email, Store store) {
        ValidationUtil.requireValidEmail(email, "Enter a valid email");
        ServiceUtil.setIfPresent(email, store::setEmail);
    }

    private Store fetchStore(Long storeID) {
        return ServiceUtil.findOrThrow(storeRepository, storeID, "Store");
    }
}
