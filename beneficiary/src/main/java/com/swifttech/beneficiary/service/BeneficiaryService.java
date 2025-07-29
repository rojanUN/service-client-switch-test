package com.swifttech.beneficiary.service;

import com.swifttech.beneficiary.model.CreateBeneficiaryRequest;
import com.swifttech.beneficiary.model.GlobalResponse;

public interface BeneficiaryService {
    GlobalResponse createBeneficiary(CreateBeneficiaryRequest request);
}
