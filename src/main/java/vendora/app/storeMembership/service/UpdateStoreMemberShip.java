package vendora.app.storeMembership.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.exception.BadRequestException;
import vendora.app.storeMembership.dtos.StoreMemberShipRequest;
import vendora.app.storeMembership.dtos.StoreMemberShipResponse;
import vendora.app.storeMembership.util.StoreMemberShipRepository;
import vendora.app.storeMembership.util.StoreMembership;
import vendora.app.util.ServiceUtil;
import vendora.app.util.ValidationUtil;

@Service
@RequiredArgsConstructor
public class UpdateStoreMemberShip {
    private final StoreMemberShipRepository storeMemberShipRepository;

    @Transactional
    public StoreMemberShipResponse execute(Long storeMemberId, StoreMemberShipRequest request) {
        if (storeMemberId == null || storeMemberId < 1) {
            throw new BadRequestException("Store member ID must be positive");
        }
        StoreMembership storeMembership = fetchStoreMembership(storeMemberId);
        setIfStoreMemberShipDataProvided(storeMembership, request);
        return StoreMemberShipResponse.toStoreMemberShipResponse(storeMemberShipRepository.save(storeMembership));
    }

    private StoreMembership fetchStoreMembership(Long id) {
        return ServiceUtil.findOrThrow(storeMemberShipRepository, id, "StoreMemberShip");
    }

    private void setIfStoreMemberShipDataProvided(StoreMembership storeMembership,
            StoreMemberShipRequest request) {
        ServiceUtil.setIfPresent(request.dateOfBirth(), storeMembership::setDateOfBirth);
        ServiceUtil.setIfPresent(request.firstName(), storeMembership::setFirstName);
        ServiceUtil.setIfPresent(request.lastName(), storeMembership::setLastName);
        ServiceUtil.setIfPresent(request.middleName(), storeMembership::setMiddleName);
        ServiceUtil.setIfPresent(request.phoneNumber(), storeMembership::setPhoneNumber);
        ServiceUtil.setIfPresent(request.role(), storeMembership::setStoreRole);
        ServiceUtil.setIfPresent(request.LGA(), storeMembership.getAddress()::setLGA);
        ServiceUtil.setIfPresent(request.state(), storeMembership.getAddress()::setState);
        ServiceUtil.setIfPresent(request.stateOfOrigin(), storeMembership.getAddress()::setStateOfOrigin);
        ServiceUtil.setIfPresent(request.town(), storeMembership.getAddress()::setTown);
        ServiceUtil.setIfPresent(request.zipcode(), storeMembership.getAddress()::setZipcode);
        ServiceUtil.setIfPresent(request.country(), storeMembership.getAddress()::setCountry);
        if (request.email() != null || !request.email().isBlank()) {
            ValidationUtil.requireValidEmail(request.email(), "Enter a valid email");
        }
        ServiceUtil.setIfPresent(request.email(), storeMembership.getUser()::setEmail);
    }

}
