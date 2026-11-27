package vendora.app.storeOwner.util;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import vendora.app.storeOwner.dtos.StoreOwnerRequest;
import vendora.app.storeOwner.dtos.StoreOwnerResponse;
import vendora.app.storeOwner.service.CreateStoreOwner;
import vendora.app.storeOwner.service.DeleteStoreOwner;
import vendora.app.storeOwner.service.GetStoreOwner;
import vendora.app.storeOwner.service.StoreOwnerSearch;
import vendora.app.storeOwner.service.UpdateStoreowner;

@RestController
@RequestMapping("/api/v1/store-owners")
@RequiredArgsConstructor
public class StoreOwnerController {

    private final CreateStoreOwner createStoreOwner;
    private final GetStoreOwner getStoreOwner;
    private final StoreOwnerSearch storeOwnerSearch;
    private final UpdateStoreowner updateStoreowner;
    private final DeleteStoreOwner deleteStoreOwner;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StoreOwnerResponse create(
            @Valid @RequestBody StoreOwnerRequest request) {

        return createStoreOwner.execute(request);
    }

    @GetMapping("/{id}")
    public StoreOwnerResponse getById(@PathVariable Long id) {

        return getStoreOwner.execute(id);
    }

    @GetMapping
    public Page<StoreOwnerResponse> search(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String middleName,
            @PageableDefault(size = 10) Pageable pageable) {

        return storeOwnerSearch.execute(
                firstName,
                lastName,
                state,
            middleName,
                pageable);
    }

    @PutMapping("/{id}")
    public StoreOwnerResponse update(
            @PathVariable Long id,
            @RequestBody StoreOwnerRequest request) {

        return updateStoreowner.execute(id, request);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {

        return deleteStoreOwner.execute(id);
    }
}
