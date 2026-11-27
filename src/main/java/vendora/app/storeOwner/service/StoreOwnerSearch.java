package vendora.app.storeOwner.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vendora.app.storeOwner.dtos.StoreOwnerResponse;
import vendora.app.storeOwner.util.StoreOwner;
import vendora.app.storeOwner.util.StoreOwnerRepository;
import vendora.app.storeOwner.util.StoreOwnerSpecification;

@Service
@RequiredArgsConstructor
public class StoreOwnerSearch {
    private final StoreOwnerRepository storeOwnerRepository;

    public Page<StoreOwnerResponse> execute(String firstName, String lastName, String state, String middleName,
            Pageable pageable) {
        Specification<StoreOwner> specification = Specification.unrestricted();

        specification = specification
                .and(StoreOwnerSpecification.hasFirstName(firstName))
                .and(StoreOwnerSpecification.hasLastName(lastName))
                .and(StoreOwnerSpecification.hasState(state))
                .and(StoreOwnerSpecification.hasMiddleName(middleName));

        return storeOwnerRepository.findAll(specification, pageable).map(StoreOwnerResponse::toStoreOwnerResponse);
    }
}
