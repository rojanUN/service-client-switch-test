package com.swifttech.customer.communication.adapter;

import com.swifttech.BeneficiaryServiceGrpc;
import com.swifttech.CreateBeneficiaryRequest;
import com.swifttech.customer.communication.BeneficiaryCommunication;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "service-client.type", havingValue = "grpc")
@RequiredArgsConstructor
public class BeneficiaryCommunicationGrpcAdapter implements BeneficiaryCommunication {

    private final BeneficiaryServiceGrpc.BeneficiaryServiceBlockingStub beneficiaryServiceStub;

    @Override
    public Object createBeneficiary(Object request) {
        com.swifttech.customer.model.CreateCustomerRequest createCustomerRequest = (com.swifttech.customer.model.CreateCustomerRequest) request;
        CreateBeneficiaryRequest requestBody = CreateBeneficiaryRequest.newBuilder()
                .setEmail(createCustomerRequest.getBeneficiaryEmail())
                .setPassword(createCustomerRequest.getBeneficiaryPassword())
                .setName(createCustomerRequest.getBeneficiaryName())
                .build();
        return beneficiaryServiceStub.createBeneficiary(requestBody);
    }
}
