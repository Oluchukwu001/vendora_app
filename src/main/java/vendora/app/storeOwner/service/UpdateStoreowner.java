package vendora.app.storeOwner.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.address.util.Address;
import vendora.app.storeOwner.dtos.StoreOwnerRequest;
import vendora.app.storeOwner.dtos.StoreOwnerResponse;
import vendora.app.storeOwner.util.StoreOwner;
import vendora.app.storeOwner.util.StoreOwnerRepository;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class UpdateStoreowner {
    private final StoreOwnerRepository storeOwnerRepository;

    @Transactional
    public StoreOwnerResponse execute(Long id, StoreOwnerRequest request) {
        StoreOwner storeOwner = fetchStoreOwner(id);
        Address address = storeOwner.getAddress();
        ServiceUtil.setIfPresent(request.firstName(), storeOwner::setFirstName);
        ServiceUtil.setIfPresent(request.lastName(), storeOwner::setLastname);
        ServiceUtil.setIfPresent(request.middleName(), storeOwner::setMiddleName);
        ServiceUtil.setIfPresent(request.country(), address::setCountry);
        ServiceUtil.setIfPresent(request.LGA(), address::setLGA);
        ServiceUtil.setIfPresent(request.state(), address::setState);
        ServiceUtil.setIfPresent(request.stateOfOrigin(), address::setStateOfOrigin);
        ServiceUtil.setIfPresent(request.town(), address::setTown);
        ServiceUtil.setIfPresent(request.zipcode(), address::setZipcode);
        ServiceUtil.setIfPresent(request.email(), storeOwner.getUser()::setEmail);
        ServiceUtil.setIfPresent(request.password(), storeOwner.getUser()::setPassword);
        ServiceUtil.setIfPresent(request.phoneNumber(), storeOwner::setPhoneNumber);
        ServiceUtil.setIfPresent(request.dateOfBirth(), storeOwner::setDateOfBirth);
        return StoreOwnerResponse.toStoreOwnerResponse(storeOwnerRepository.save(storeOwner));
    }

    private StoreOwner fetchStoreOwner(Long storeOwnerId) {
        return ServiceUtil.findOrThrow(storeOwnerRepository, storeOwnerId, "StoreOwner");
    }

}
