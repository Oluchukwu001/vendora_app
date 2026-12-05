
package vendora.app.customer.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.customer.dtos.CustomerResponse;

import vendora.app.customer.util.Customer;
import vendora.app.customer.util.CustomerRepository;
import vendora.app.customer.util.CustomerSpecification;

@Service
@RequiredArgsConstructor
public class CustomerSpecificationSearch {

        private final CustomerRepository customerRepository;

        @Transactional(readOnly = true)
        public Page<CustomerResponse> execute(
                        String firstName,
                        String lastName,
                        String phoneNumber,
                        String email,
                        String country,
                        String state,
                        String lga,
                        String town,
                        Boolean active,
                        Pageable pageable) {

                Specification<Customer> specification = CustomerSpecification.isNotDeleted();

                specification = specification.and(
                                CustomerSpecification.hasFirstName(firstName));

                specification = specification.and(
                                CustomerSpecification.hasLastName(lastName));

                specification = specification.and(
                                CustomerSpecification.hasPhoneNumber(phoneNumber));

                specification = specification.and(
                                CustomerSpecification.hasEmail(email));

                specification = specification.and(
                                CustomerSpecification.hasCountry(country));

                specification = specification.and(
                                CustomerSpecification.hasState(state));

                specification = specification.and(
                                CustomerSpecification.hasLGA(lga));

                specification = specification.and(
                                CustomerSpecification.hasTown(town));

                specification = specification.and(
                                CustomerSpecification.hasActive(active));

                return customerRepository.findAll(specification, pageable)
                                .map(CustomerResponse::toCustomerResponse);
        }
}
