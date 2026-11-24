package vendora.app.store.util;



import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import vendora.app.store.dtos.StoreRequest;
import vendora.app.store.dtos.StoreResponse;
import vendora.app.store.service.CreateStore;
import vendora.app.store.service.UpdateStore;
import vendora.app.store.service.GetStoreByID;
import vendora.app.store.service.DeleteStoreByID;
import vendora.app.store.service.StoreSearch;

@RestController
@RequestMapping("/api/v1/stores")
@RequiredArgsConstructor
public class StoreController {

    private final CreateStore createStore;
    private final UpdateStore updateStore;
    private final GetStoreByID getStoreByID;
    private final DeleteStoreByID deleteStoreByID;
    private final StoreSearch storeSearch;

    // CREATE STORE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StoreResponse createStore(@Valid @RequestBody StoreRequest request) {
        return createStore.execute(request);
    }

    // UPDATE STORE
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/{storeID}")
    public StoreResponse updateStore(
            @PathVariable Long storeID,
            @RequestBody StoreRequest request) {

        return updateStore.execute(storeID, request);
    }

    // GET STORE BY ID
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{storeID}")
    public StoreResponse getStoreByID(@PathVariable Long storeID) {
        return getStoreByID.execute(storeID);
    }

    // DELETE STORE BY ID
    @ResponseStatus(HttpStatus.OK)
    @DeleteMapping("/{storeID}/{storeOwnerID}")
    public String deleteStoreByID(@PathVariable Long storeID,@PathVariable  Long storeOwnerID) throws Exception {
        return deleteStoreByID.execute(storeID,storeOwnerID);
    }

    // SEARCH STORES
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/search")
    public Page<StoreResponse> searchStore(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String phoneNumber,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String LGA,
            @RequestParam(required = false) String town,
            @RequestParam(required = false) String zipcode,
            @RequestParam (defaultValue = "10")int size,
            @RequestParam (defaultValue = "0") int page
        ) {
            Pageable pageable = PageRequest.of(page, size,Sort.by("name").ascending());
        return storeSearch.searchStore(
                name,
                email,
                phoneNumber,
                country,
                state,
                LGA,
                town,
                zipcode,
                pageable
            );
    }
}
