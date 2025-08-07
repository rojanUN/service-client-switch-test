package com.swifttech.customer.serviceclient.beneficiary;

import com.swifttech.beneficiary.model.CreateBeneficiaryRequest;
import com.swifttech.beneficiary.service.BeneficiaryService;
import com.swifttech.beneficiary.model.GlobalResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@ConditionalOnProperty(name = "service-client.type", havingValue = "rest")
@RequiredArgsConstructor
public class BeneficiaryRestServiceClient implements BeneficiaryService {

    private final WebClient webClient;

    @Value("${service.url.rest.beneficiary}")
    private String baseUrl;

//    @Override
//    public Object createBeneficiary(Object request) {
//        CreateCustomerRequest requestBody = (CreateCustomerRequest) request;
//        CreateBeneficiaryRequest beneficiaryRequest = new CreateBeneficiaryRequest();
//
//        beneficiaryRequest.setEmail(requestBody.getBeneficiaryEmail());
//        beneficiaryRequest.setName(requestBody.getBeneficiaryName());
//        beneficiaryRequest.setPassword(requestBody.getBeneficiaryPassword());
//
//        return webClient.post()
//                .uri(baseUrl + "/beneficiaries/create")
//                .contentType(MediaType.APPLICATION_JSON)
//                .bodyValue(beneficiaryRequest)
//                .retrieve()
//                .bodyToMono(GlobalResponse.class)
//                .block();
//    }

    @Override
    public GlobalResponse createBeneficiary(CreateBeneficiaryRequest request) {
         return webClient.post()
                .uri(baseUrl + "/beneficiaries/create")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GlobalResponse.class)
                .block();
    }
}
