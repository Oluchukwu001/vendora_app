package vendora.app.customer.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vendora.app.customer.dtos.CustomerResponse;
import vendora.app.customer.util.CustomerRepository;
import vendora.app.exception.BadRequestException;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class GetCustomerById {
    private final CustomerRepository customerRepository;

    public CustomerResponse execute(Long id) {
        if (id == null) {
            throw new BadRequestException("Customer ID can't be null");
        }
        return CustomerResponse.toCustomerResponse(ServiceUtil.findOrThrow(customerRepository, id, "Customer"));
    }

}
