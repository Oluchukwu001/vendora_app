package vendora.app.storeMembership.service;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vendora.app.store.eums.StoreRole;
import vendora.app.storeMembership.dtos.StoreMemberShipResponse;
import vendora.app.storeMembership.util.StoreMemberShipRepository;
import vendora.app.storeMembership.util.StoreMemberSpecification;
import vendora.app.storeMembership.util.StoreMembership;

@Service 
@RequiredArgsConstructor
public class StoreMemberSearch {

    private final StoreMemberShipRepository storeMemberShipRepository;

    public Page<StoreMemberShipResponse> searchStoreMembers(
            String firstName,
            String lastName,
            String middleName,
            LocalDate dateOfBirth,
            StoreRole storeRole,
            String country,
            String state,
            String lga,
            String town,
            Boolean active,
            Long storeId,
            Pageable pageable) {

        Specification<StoreMembership> specification =
                Specification.<StoreMembership>unrestricted()
                        .and(StoreMemberSpecification.hasFirstName(firstName))
                        .and(StoreMemberSpecification.hasLastName(lastName))
                        .and(StoreMemberSpecification.hasMiddleName(middleName))
                        .and(StoreMemberSpecification.hasDateOfBirth(dateOfBirth))
                        .and(StoreMemberSpecification.hasStoreRole(storeRole))
                        .and(StoreMemberSpecification.hasCountry(country))
                        .and(StoreMemberSpecification.hasState(state))
                        .and(StoreMemberSpecification.hasLGA(lga))
                        .and(StoreMemberSpecification.hasTown(town))
                        .and(StoreMemberSpecification.hasActive(active))
                        .and(StoreMemberSpecification.hasStoreId(storeId));

        return storeMemberShipRepository.findAll(specification, pageable)
                .map(StoreMemberShipResponse::toStoreMemberShipResponse);
    }
}