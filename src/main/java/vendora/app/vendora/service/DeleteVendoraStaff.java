package vendora.app.vendora.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.user.util.User;
import vendora.app.user.util.UserRepository;
import vendora.app.util.ServiceUtil;
import vendora.app.vendora.util.VendoraStaff;
import vendora.app.vendora.util.VendoraStaffRepository;

@Service
@RequiredArgsConstructor
public class DeleteVendoraStaff {
    private final VendoraStaffRepository vendoraStaffRepository;
    private final UserRepository userRepository;

    @Transactional
    public void execute(Long id) {
        VendoraStaff staff = fetchStaff(id);
        User user = staff.getUser();

        // Staff holds the FK to user, so delete staff first, then the user.
        // Address is removed automatically (cascade ALL + orphanRemoval).
        vendoraStaffRepository.delete(staff);
        userRepository.delete(user);
    }

    private VendoraStaff fetchStaff(Long staffId) {
        return ServiceUtil.findOrThrow(vendoraStaffRepository, staffId, "VendoraStaff");
    }
}