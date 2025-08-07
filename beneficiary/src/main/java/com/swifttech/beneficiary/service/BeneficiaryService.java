package com.swifttech.beneficiary.service;

import com.swifttech.beneficiary.entity.BeneficiaryEntity;
import com.swifttech.beneficiary.model.CreateBeneficiaryRequest;
import com.swifttech.beneficiary.model.GlobalResponse;

import java.util.List;

public interface BeneficiaryService {
    GlobalResponse createBeneficiary(CreateBeneficiaryRequest request);

    default List<BeneficiaryEntity> getBeneficiaries() {
        return null;
    }
}
