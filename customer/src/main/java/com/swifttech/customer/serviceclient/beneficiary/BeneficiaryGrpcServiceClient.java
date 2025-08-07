package com.swifttech.customer.serviceclient.beneficiary;

import com.swifttech.BeneficiaryServiceGrpc;
import com.swifttech.beneficiary.model.GlobalResponse;
import com.swifttech.beneficiary.service.BeneficiaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "service-client.type", havingValue = "grpc")
@RequiredArgsConstructor
public class BeneficiaryGrpcServiceClient implements BeneficiaryService {

    private final BeneficiaryServiceGrpc.BeneficiaryServiceBlockingStub beneficiaryServiceStub;

    //    @Override
//    public Object createBeneficiary(Object request) {
//        com.swifttech.customer.model.CreateCustomerRequest createCustomerRequest = (com.swifttech.customer.model.CreateCustomerRequest) request;
//        CreateBeneficiaryRequest requestBody = CreateBeneficiaryRequest.newBuilder()
//                .setEmail(createCustomerRequest.getBeneficiaryEmail())
//                .setPassword(createCustomerRequest.getBeneficiaryPassword())
//                .setName(createCustomerRequest.getBeneficiaryName())
//                .build();
//        return beneficiaryServiceStub.createBeneficiary(requestBody);
//    }
    @Override
    public GlobalResponse createBeneficiary(com.swifttech.beneficiary.model.CreateBeneficiaryRequest request) {
        com.swifttech.CreateBeneficiaryRequest beneficiaryRequest = com.swifttech.CreateBeneficiaryRequest.newBuilder()
                .setEmail(request.getEmail())
                .setPassword(request.getPassword())
                .setName(request.getName())
                .build();
        com.swifttech.GlobalResponse response = beneficiaryServiceStub.createBeneficiary(beneficiaryRequest);
//        if (response.hasData()) {
//            Any any = response.getData();
//
//            if (any.is(BeneficiaryList.class)) {
//                try {
//                    BeneficiaryList list = any.unpack(BeneficiaryList.class);
//                } catch (InvalidProtocolBufferException e) {
//                    e.printStackTrace();
//                }
//            }
//        }
        return new GlobalResponse(response.getData(), response.getMessage());
    }
}
