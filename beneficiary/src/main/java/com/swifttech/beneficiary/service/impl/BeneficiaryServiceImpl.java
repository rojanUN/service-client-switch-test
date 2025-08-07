package com.swifttech.beneficiary.service.impl;

import com.swifttech.beneficiary.entity.BeneficiaryEntity;
import com.swifttech.beneficiary.model.CreateBeneficiaryRequest;
import com.swifttech.beneficiary.model.GlobalResponse;
import com.swifttech.beneficiary.repository.BeneficiaryRepository;
import com.swifttech.beneficiary.service.BeneficiaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BeneficiaryServiceImpl implements BeneficiaryService {

    private final BeneficiaryRepository beneficiaryRepository;

    @Override
    public GlobalResponse createBeneficiary(CreateBeneficiaryRequest request) {
        BeneficiaryEntity beneficiary = new BeneficiaryEntity();
        beneficiary.setEmail(request.getEmail());
        beneficiary.setPassword(request.getPassword());
        beneficiary.setName(request.getName());

        beneficiaryRepository.save(beneficiary);

        return new GlobalResponse(beneficiary.getEmail(), "beneficiary created");
    }

    @Override
    public List<BeneficiaryEntity> getBeneficiaries() {
        return beneficiaryRepository.findAll();
    }
}
