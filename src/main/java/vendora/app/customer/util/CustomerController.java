
package vendora.app.customer.util;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import vendora.app.customer.dtos.CustomerRequest;
import vendora.app.customer.dtos.CustomerResponse;
import vendora.app.customer.service.CreateCustomer;
import vendora.app.customer.service.UpdateCustomer;
import vendora.app.customer.service.DeleteCustomer;
import vendora.app.customer.service.CustomerSpecificationSearch;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

        private final CreateCustomer createCustomer;
        private final UpdateCustomer updateCustomer;
        private final DeleteCustomer deleteCustomer;
        private final CustomerSpecificationSearch customerSpecificationSearch;

        // Create customer
        @PostMapping
        public ResponseEntity<CustomerResponse> create(
                        @Valid @RequestBody CustomerRequest request) {

                return ResponseEntity.status(HttpStatus.CREATED)
                                .body(createCustomer.execute(request));
        }

        // Update customer
        @PutMapping("/{customerId}")
        public ResponseEntity<CustomerResponse> update(
                        @PathVariable Long customerId,
                        @Valid @RequestBody CustomerRequest request) {

                return ResponseEntity.ok(
                                updateCustomer.execute(customerId, request));
        }

        // Soft delete customer
        @DeleteMapping("/{customerId}")
        public ResponseEntity<String> delete(
                        @PathVariable Long customerId) {

                return ResponseEntity.ok(
                                deleteCustomer.execute(customerId));
        }

        // Search customers
        @GetMapping("/search")
        public ResponseEntity<Page<CustomerResponse>> search(

                        @RequestParam(required = false) String firstName,
                        @RequestParam(required = false) String lastName,
                        @RequestParam(required = false) String phoneNumber,
                        @RequestParam(required = false) String email,
                        @RequestParam(required = false) String country,
                        @RequestParam(required = false) String state,
                        @RequestParam(required = false) String lga,
                        @RequestParam(required = false) String town,
                        @RequestParam(required = false) Boolean active,

                        @RequestParam(defaultValue = "0") int page,
                        @RequestParam(defaultValue = "10") int size,
                        @RequestParam(defaultValue = "createdAt") String sortBy,
                        @RequestParam(defaultValue = "DESC") String direction) {

                Sort sort = direction.equalsIgnoreCase("ASC")
                                ? Sort.by(sortBy).ascending()
                                : Sort.by(sortBy).descending();

                Pageable pageable = PageRequest.of(page, size, sort);

                return ResponseEntity.ok(
                                customerSpecificationSearch.execute(
                                                firstName,
                                                lastName,
                                                phoneNumber,
                                                email,
                                                country,
                                                state,
                                                lga,
                                                town,
                                                active,
                                                pageable));
        }
}
