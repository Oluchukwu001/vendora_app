package vendora.app.store.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.exception.BadRequestException;
import vendora.app.exception.NotFoundException;
import vendora.app.store.util.Store;
import vendora.app.store.util.StoreRepository;

@Service
@RequiredArgsConstructor
public class DeleteStoreByID {

    private final StoreRepository storeRepository;

    @Transactional
    public String execute(Long id) throws Exception {

        if (id == null) {
            throw new BadRequestException("ID cannot be null");
        }

        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Store with ID " + id + " not found"));

        storeRepository.delete(store);

        return "Store successfully deleted";
    }
}
