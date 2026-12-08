package vendora.app.vendora.util;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import vendora.app.vendora.dtos.CreateStaffRequest;
import vendora.app.vendora.dtos.StaffResponse;
import vendora.app.vendora.dtos.StaffSearchRequest;
import vendora.app.vendora.dtos.UpdateStaffRequest;
import vendora.app.vendora.service.CreateVendoraStaff;
import vendora.app.vendora.service.DeleteVendoraStaff;
import vendora.app.vendora.service.GetVendoraStaffById;
import vendora.app.vendora.service.UpdateVendoraStaff;
import vendora.app.vendora.service.VendoraStaffSearch;

@RestController
@RequestMapping("/api/v1/vendora/staff")
@RequiredArgsConstructor
public class VendoraStaffController {
    private final CreateVendoraStaff createVendoraStaff;   // not written yet
    private final GetVendoraStaffById getVendoraStaffById;         // not written yet
    private final UpdateVendoraStaff updateVendoraStaff;
    private final DeleteVendoraStaff deleteVendoraStaff;
    private final VendoraStaffSearch vendoraStaffSearch;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StaffResponse create(@Valid @RequestBody CreateStaffRequest request) {
        return createVendoraStaff.execute(request);
    }

    @GetMapping("/{id}")
    public StaffResponse getById(@PathVariable Long id) {
        return getVendoraStaffById.execute(id);
    }

    // Declared before nothing conflicts: "/search" is a literal path, so it wins over "/{id}"
    @GetMapping("/search")
    public Page<StaffResponse> search(StaffSearchRequest request,
            @PageableDefault(size = 20, sort = "firstName") Pageable pageable) {
        return vendoraStaffSearch.execute(request, pageable);
    }

    @PatchMapping("/{id}")
    public StaffResponse update(@PathVariable Long id,
            @Valid @RequestBody UpdateStaffRequest request) {
        return updateVendoraStaff.execute(id, request);
    }

    // @PatchMapping("/me/password")
    // @ResponseStatus(HttpStatus.NO_CONTENT)
    // public void changePassword(@Valid @RequestBody ChangePasswordRequest request) {
    //     changeVendoraStaffPassword.execute(currentStaffId(), request);
    // }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        deleteVendoraStaff.execute(id);
    }

    // private Long currentStaffId() {
    //     // TODO: read the logged-in user from SecurityContextHolder / @AuthenticationPrincipal
    //     // and resolve their VendoraStaff id. Don't take this from the URL.
    //     throw new UnsupportedOperationException("Wire this to your authentication");
    // }
}