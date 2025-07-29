package com.swifttech.customer.service.impl;

import com.swifttech.customer.CustomerEntity;
import com.swifttech.customer.communication.BeneficiaryCommunication;
import com.swifttech.customer.model.CreateCustomerRequest;
import com.swifttech.customer.model.GlobalResponse;
import com.swifttech.customer.repository.CustomerRepository;
import com.swifttech.customer.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final BeneficiaryCommunication beneficiaryCommunication;

    @Override
    public GlobalResponse createCustomerWithBeneficiary(CreateCustomerRequest request) {
        CustomerEntity customerEntity = new CustomerEntity();
        customerEntity.setFirstName(request.getFirstName());
        customerEntity.setLastName(request.getLastName());
        
        Object response = beneficiaryCommunication.createBeneficiary(request);

        customerRepository.save(customerEntity);
        return new GlobalResponse(customerEntity.getFirstName(), "customer created successfully");
    }
}
