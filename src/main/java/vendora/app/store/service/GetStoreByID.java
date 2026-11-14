package vendora.app.store.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.store.dtos.StoreResponse;
import vendora.app.store.util.StoreRepository;
import vendora.app.util.ServiceUtil;
@Service 
@RequiredArgsConstructor 
public class GetStoreByID {
    private final StoreRepository storeRepository;
    @Transactional (readOnly = true)
    public StoreResponse execute(Long storeID){
        return StoreResponse.storeResponseToDto(ServiceUtil.findOrThrow(storeRepository, storeID, "Store"));
    }
}
