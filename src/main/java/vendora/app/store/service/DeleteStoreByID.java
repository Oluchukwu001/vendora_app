package vendora.app.store.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.exception.BadRequestException;
import vendora.app.exception.NotFoundException;
import vendora.app.exception.UnauthorizedException;
import vendora.app.store.util.Store;
import vendora.app.store.util.StoreRepository;
import vendora.app.storeOwner.util.StoreOwner;

@Service
@RequiredArgsConstructor
public class DeleteStoreByID {

    private final StoreRepository storeRepository;

    @Transactional
    public String execute(Long id,Long storeOwnerId) throws Exception {

        if (id == null) {
            throw new BadRequestException("ID cannot be null");
        }

        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Store with ID " + id + " not found"));
        StoreOwner storeOwner= store.getStoreOwner();
        if(storeOwner.getId()!=storeOwnerId){
            throw new UnauthorizedException("Can't delete store not belonging to you");
        }
        storeRepository.delete(store);

        return "Store successfully deleted";
    }
}
