package com.swifttech.customer.model;

import lombok.Data;

@Data
public class CreateBeneficiaryRequest {
    private String name;
    private String email;
    private String password;
}
