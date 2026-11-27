package vendora.app.storeMembership.util;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import vendora.app.store.eums.StoreRole;
import vendora.app.storeMembership.dtos.StoreMemberShipRequest;
import vendora.app.storeMembership.dtos.StoreMemberShipResponse;
import vendora.app.storeMembership.service.CreateStoreMemberShip;
import vendora.app.storeMembership.service.DeleteStoreMemberShip;
import vendora.app.storeMembership.service.GetStoreMemeber;
import vendora.app.storeMembership.service.StoreMemberSearch;
import vendora.app.storeMembership.service.UpdateStoreMemberShip;
import vendora.app.storeMembership.service.ActivateOrDeActiveStoreMemberAccount;

@RestController
@RequestMapping("/api/v1/store-memberships")
@RequiredArgsConstructor
public class StoreMembershipController {

    private final CreateStoreMemberShip createStoreMemberShip;
    private final GetStoreMemeber getStoreMember;
    private final StoreMemberSearch storeMemberSearch;
    private final UpdateStoreMemberShip updateStoreMemberShip;
    private final ActivateOrDeActiveStoreMemberAccount activateOrDeActiveStoreMemberAccount;
    private final DeleteStoreMemberShip deleteStoreMemberShip;

    // CREATE STORE MEMBER
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StoreMemberShipResponse createStoreMember(
            @Valid @RequestBody StoreMemberShipRequest request) {

        return createStoreMemberShip.execute(request);
    }

    // GET STORE MEMBER BY ID
    @GetMapping("/{storeMemberId}")
    public StoreMemberShipResponse getStoreMember(
            @PathVariable Long storeMemberId) {

        return getStoreMember.execute(storeMemberId);
    }

    // SEARCH STORE MEMBERS
    @GetMapping
    public Page<StoreMemberShipResponse> searchStoreMembers(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            @RequestParam(required = false) String middleName,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfBirth,
            @RequestParam(required = false) StoreRole storeRole,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String lga,
            @RequestParam(required = false) String town,
            @RequestParam(required = false) Boolean active,
            @RequestParam(required = false) Long storeId,
            @PageableDefault(size = 10) Pageable pageable) {

        return storeMemberSearch.searchStoreMembers(
                firstName,
                lastName,
                middleName,
                dateOfBirth,
                storeRole,
                country,
                state,
                lga,
                town,
                active,
                storeId,
                pageable);
    }

    // UPDATE STORE MEMBER
    @PutMapping("/{storeMemberId}")
    public StoreMemberShipResponse updateStoreMember(
            @PathVariable Long storeMemberId,
            @Valid @RequestBody StoreMemberShipRequest request) {

        return updateStoreMemberShip.execute(storeMemberId, request);
    }

    // DEACTIVATE STORE MEMBER
    @PatchMapping("/{storeMemberId}/deactivate")
    public void deactivateStoreMember(
            @PathVariable Long storeMemberId) {

        activateOrDeActiveStoreMemberAccount.deactivateStoreMember(storeMemberId);
    }

    // ACTIVATE STORE MEMBER
    @PatchMapping("/{storeMemberId}/activate")
    public void activateStoreMember(
            @PathVariable Long storeMemberId) {

        activateOrDeActiveStoreMemberAccount.activateStoreMember(storeMemberId);
    }

    // DELETE STORE MEMBER
    @DeleteMapping("/{storeMemberId}")
    @ResponseStatus(HttpStatus.OK)
    public String deleteStoreMember(
            @PathVariable Long storeMemberId) {

        return deleteStoreMemberShip.execute(storeMemberId);
    }
}