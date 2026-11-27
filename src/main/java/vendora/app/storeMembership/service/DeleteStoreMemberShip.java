package vendora.app.storeMembership.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vendora.app.exception.BadRequestException;
import vendora.app.storeMembership.util.StoreMemberShipRepository;
import vendora.app.storeMembership.util.StoreMembership;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class DeleteStoreMemberShip {
    private final StoreMemberShipRepository storeMemberShipRepository;

    public String execute(Long storeMemberId) {
        if (storeMemberId == null || storeMemberId < 1) {
            throw new BadRequestException("Store Member ID must be positive");
        }
        StoreMembership storeMembership = fetchStoreMembership(storeMemberId);
        storeMemberShipRepository.delete(storeMembership);
        return "Store member deleted successfully";

    }

    private StoreMembership fetchStoreMembership(Long id) {
        return ServiceUtil.findOrThrow(storeMemberShipRepository, id, "StoreMemberShip");
    }

}
