package vendora.app.storeMembership.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import vendora.app.exception.BadRequestException;
import vendora.app.storeMembership.util.StoreMemberShipRepository;
import vendora.app.storeMembership.util.StoreMembership;

@Service
@RequiredArgsConstructor
public class ActivateOrDeActiveStoreMemberAccount {

    private final StoreMemberShipRepository storeMemberShipRepository;

    @Transactional
    public void deactivateStoreMember(Long membershipId) {

        StoreMembership membership = storeMemberShipRepository
                .findById(membershipId)
                .orElseThrow(() -> new EntityNotFoundException("Store membership not found"));

        if (!membership.isActive()) {
            throw new BadRequestException(
                    "Store member is already deactivated");
        }

        membership.setActive(false);
    }

    @Transactional
    public void activateStoreMember(Long membershipId) {

        StoreMembership membership = storeMemberShipRepository
                .findById(membershipId)
                .orElseThrow(() -> new EntityNotFoundException("Store membership not found"));

        if (membership.isActive()) {
            throw new BadRequestException(
                    "Store member is already active");
        }

        membership.setActive(true);
    }
}