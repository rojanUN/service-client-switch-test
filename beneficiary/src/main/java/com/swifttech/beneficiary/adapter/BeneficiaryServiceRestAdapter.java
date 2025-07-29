package com.swifttech.beneficiary.adapter;

import com.swifttech.beneficiary.model.CreateBeneficiaryRequest;
import com.swifttech.beneficiary.model.GlobalResponse;
import com.swifttech.beneficiary.service.BeneficiaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryServiceRestAdapter {
    private final BeneficiaryService beneficiaryService;

    @PostMapping("/create")
    public ResponseEntity<GlobalResponse> createBeneficiary(@RequestBody CreateBeneficiaryRequest request) {
        return ResponseEntity.ok(beneficiaryService.createBeneficiary(request));

    }
}
