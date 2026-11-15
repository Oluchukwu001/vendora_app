package vendora.app.store.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vendora.app.store.dtos.StoreResponse;
import vendora.app.store.util.Store;
import vendora.app.store.util.StoreRepository;

@Service
@RequiredArgsConstructor
public class StoreSearch {
    private final StoreRepository storeRepository;

    public Page<StoreResponse> searchStore(String name,
            String email,
            String phoneNumber,
            String country,
            String state,
            String LGA,
            String town,
            String zipcode,
        Pageable pageable) {
        Specification<Store> specification = Specification.unrestricted();
        specification = specification
                .and(StoreSpecification.hasName(name))
                .and(StoreSpecification.hasCountry(country))
                .and(StoreSpecification.hasLGA(LGA))
                .and(StoreSpecification.hasPhoneNumber(phoneNumber))
                .and(StoreSpecification.hasState(state))
                .and(StoreSpecification.hasTown(town))
                .and(StoreSpecification.hasZipCode(zipcode))
                .and(StoreSpecification.hasEmail(email));
        return storeRepository.findAll(specification,pageable).map(StoreResponse::storeResponseToDto);
    }
}
