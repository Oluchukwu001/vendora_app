package vendora.app.storeOwner.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.storeOwner.util.StoreOwner;
import vendora.app.storeOwner.util.StoreOwnerRepository;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class DeleteStoreOwner {
    private final StoreOwnerRepository storeOwnerRepository;
    @Transactional 
    public String execute(Long storeOwnerId) {
        if (storeOwnerId == null || storeOwnerId < 0) {
            throw new IllegalArgumentException("StoreOwner ID can't be null or less than zero");
        }
        StoreOwner storeOwner = fetchStoreOwner(storeOwnerId);
        storeOwnerRepository.delete(storeOwner);
        return "StoreOwner deleted successfully";
    }

    private StoreOwner fetchStoreOwner(Long storeOwnerId) {
        return ServiceUtil.findOrThrow(storeOwnerRepository, storeOwnerId, "StoreOwner");
    }
}
