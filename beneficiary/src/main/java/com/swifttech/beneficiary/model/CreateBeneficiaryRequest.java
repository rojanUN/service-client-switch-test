package com.swifttech.beneficiary.model;

import lombok.Data;

@Data
public class CreateBeneficiaryRequest {
    private String name;
    private String email;
    private String password;
}
