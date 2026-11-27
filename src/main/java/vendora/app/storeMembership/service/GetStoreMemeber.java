package vendora.app.storeMembership.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vendora.app.storeMembership.dtos.StoreMemberShipResponse;
import vendora.app.storeMembership.util.StoreMemberShipRepository;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class GetStoreMemeber {
    private final StoreMemberShipRepository storeMemberShipRepository;

    public StoreMemberShipResponse execute(Long storeMemberId) {
        return StoreMemberShipResponse.toStoreMemberShipResponse(
                ServiceUtil.findOrThrow(storeMemberShipRepository, storeMemberId, "StoreMember"));
    }
}
