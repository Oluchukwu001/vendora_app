package vendora.app.vendora.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.vendora.dtos.StaffResponse;
import vendora.app.vendora.dtos.StaffSearchRequest;
import vendora.app.vendora.util.VendoraStaff;
import vendora.app.vendora.util.VendoraStaffRepository;
import vendora.app.vendora.util.VendoraStaffSpecification;

@Service
@RequiredArgsConstructor
public class VendoraStaffSearch {
    private final VendoraStaffRepository vendoraStaffRepository;

    @Transactional(readOnly = true)
    public Page<StaffResponse> execute(StaffSearchRequest request, Pageable pageable) {
        Specification<VendoraStaff> spec = Specification
                .where(VendoraStaffSpecification.fetchUser())
                .and(VendoraStaffSpecification.hasFirstName(request.firstName()))
                .and(VendoraStaffSpecification.hasLastName(request.lastName()))
                .and(VendoraStaffSpecification.hasPhoneNumber(request.phoneNumber()))
                .and(VendoraStaffSpecification.hasEmail(request.email()))
                .and(VendoraStaffSpecification.hasJobTitle(request.jobTitle()))
                .and(VendoraStaffSpecification.hasState(request.state()))
                .and(VendoraStaffSpecification.hasRole(request.role()));

        return vendoraStaffRepository.findAll(spec, pageable)
                .map(StaffResponse::toVendoraStaff);
    }
}