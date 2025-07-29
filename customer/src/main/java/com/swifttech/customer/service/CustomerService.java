package com.swifttech.customer.service;

import com.swifttech.customer.model.GlobalResponse;
import com.swifttech.customer.model.CreateCustomerRequest;

public interface CustomerService {
    GlobalResponse createCustomerWithBeneficiary(CreateCustomerRequest request);
}
