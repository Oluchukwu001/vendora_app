package vendora.app.storeOwner.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.storeOwner.dtos.StoreOwnerResponse;
import vendora.app.storeOwner.util.StoreOwnerRepository;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class GetStoreOwner {
    private final StoreOwnerRepository storeOwnerRepository;

    @Transactional(readOnly = true)
    public StoreOwnerResponse execute(Long storeOwnerId) {
        return StoreOwnerResponse
                .toStoreOwnerResponse(ServiceUtil.findOrThrow(storeOwnerRepository, storeOwnerId, "StoreOwner"));
    }
}
