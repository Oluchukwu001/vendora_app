
package vendora.app.customer.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.customer.util.Customer;
import vendora.app.customer.util.CustomerRepository;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class DeleteCustomer {

    private final CustomerRepository customerRepository;

    @Transactional
    public String execute(Long customerId) {

        Customer customer = ServiceUtil.findOrThrow(
                customerRepository, customerId, "Customer");

        customer.setActive(false);
        customer.setDeleted(true);

        customerRepository.save(customer);

        return "Customer deleted successfully";
    }
}
