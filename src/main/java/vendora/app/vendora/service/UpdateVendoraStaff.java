package vendora.app.vendora.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.address.util.Address;
import vendora.app.util.ServiceUtil;
import vendora.app.vendora.dtos.StaffResponse;
import vendora.app.vendora.dtos.UpdateStaffRequest;
import vendora.app.vendora.util.VendoraStaff;
import vendora.app.vendora.util.VendoraStaffRepository;

@Service
@RequiredArgsConstructor
public class UpdateVendoraStaff {
    private final VendoraStaffRepository vendoraStaffRepository;

    @Transactional
    public StaffResponse execute(Long id, UpdateStaffRequest request) {
        VendoraStaff staff = fetchStaff(id);

        updatePersonalInfo(staff, request);
        updateAddress(staff, request);
        updateUser(staff, request);
        return StaffResponse.toVendoraStaff(staff);
    }

    private void updatePersonalInfo(VendoraStaff staff,UpdateStaffRequest request) {
        ServiceUtil.setIfPresent(request.firstName(), staff::setFirstName);
        ServiceUtil.setIfPresent(request.lastName(), staff::setLastName);
        ServiceUtil.setIfPresent(request.middleName(), staff::setMiddleName);
        ServiceUtil.setIfPresent(request.phoneNumber(), staff::setPhoneNumber);
        ServiceUtil.setIfPresent(request.dateOfBirth(), staff::setDateOfBirth);
        ServiceUtil.setIfPresent(request.role(), staff::setPlatformRole);
        ServiceUtil.setIfPresent(request.jobTitle(), staff::setJobTitle);
    }

    private void updateAddress(VendoraStaff staff, UpdateStaffRequest request) {
        Address address = staff.getAddress();
        if (address == null) {
            address = new Address();
            staff.setAddress(address);
        }
        ServiceUtil.setIfPresent(request.country(), address::setCountry);
        ServiceUtil.setIfPresent(request.state(), address::setState);
        ServiceUtil.setIfPresent(request.LGA(), address::setLGA);
        ServiceUtil.setIfPresent(request.town(), address::setTown);
        ServiceUtil.setIfPresent(request.zipcode(), address::setZipcode);
        ServiceUtil.setIfPresent(request.stateOfOrigin(), address::setStateOfOrigin);
    }

    private void updateUser(VendoraStaff staff, UpdateStaffRequest request) {
        ServiceUtil.setIfPresent(request.email(), staff.getUser()::setEmail);
    }

    private VendoraStaff fetchStaff(Long staffId) {
        return ServiceUtil.findOrThrow(vendoraStaffRepository, staffId, "VendoraStaff");
    }
}
