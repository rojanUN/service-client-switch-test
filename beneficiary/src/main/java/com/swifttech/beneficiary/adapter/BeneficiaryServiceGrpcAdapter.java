package com.swifttech.beneficiary.adapter;

import com.swifttech.BeneficiaryServiceGrpc;
import com.swifttech.CreateBeneficiaryRequest;
import com.swifttech.GlobalResponse;
import com.swifttech.beneficiary.service.BeneficiaryService;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;


@GrpcService
@RequiredArgsConstructor
public class BeneficiaryServiceGrpcAdapter extends BeneficiaryServiceGrpc.BeneficiaryServiceImplBase {
    private final BeneficiaryService beneficiaryService;

    @Override
    public void createBeneficiary(CreateBeneficiaryRequest request, StreamObserver<GlobalResponse> responseObserver) {
        //build object for service level data representation
        com.swifttech.beneficiary.model.CreateBeneficiaryRequest domainRequest = new com.swifttech.beneficiary.model.CreateBeneficiaryRequest();
        domainRequest.setName(request.getName());
        domainRequest.setEmail(request.getEmail());
        domainRequest.setPassword(request.getPassword());

        //call service method
        com.swifttech.beneficiary.model.GlobalResponse response = beneficiaryService.createBeneficiary(domainRequest);

        //build response for grpc
        GlobalResponse globalResponse = GlobalResponse.newBuilder().setMessage(response.getMessage()).build();
        responseObserver.onNext(globalResponse);
        responseObserver.onCompleted();
    }
}
