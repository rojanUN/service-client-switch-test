package com.swifttech.customer.model;

import lombok.Data;

@Data
public class CreateCustomerRequest {
    private String firstName;
    private String lastName;
    private String beneficiaryName;
    private String beneficiaryEmail;
    private String beneficiaryPassword;
}
