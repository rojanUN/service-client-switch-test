package com.swifttech.customer.service.impl;

import com.swifttech.beneficiary.model.CreateBeneficiaryRequest;
import com.swifttech.beneficiary.service.BeneficiaryService;
import com.swifttech.customer.entity.CustomerEntity;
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
    private final BeneficiaryService beneficiaryService;

    @Override
    public GlobalResponse createCustomerWithBeneficiary(CreateCustomerRequest request) {
        CustomerEntity customerEntity = new CustomerEntity();
        customerEntity.setFirstName(request.getFirstName());
        customerEntity.setLastName(request.getLastName());

        CreateBeneficiaryRequest createBeneficiaryRequest = new CreateBeneficiaryRequest();
        createBeneficiaryRequest.setEmail(request.getBeneficiaryEmail());
        createBeneficiaryRequest.setName(request.getBeneficiaryName());
        createBeneficiaryRequest.setPassword(request.getBeneficiaryPassword());

        Object response = beneficiaryService.createBeneficiary(createBeneficiaryRequest);

        customerRepository.save(customerEntity);
        return new GlobalResponse(customerEntity.getFirstName(), "customer created successfully");
    }
}
