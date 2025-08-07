package com.swifttech.beneficiary.adapter;

import com.google.protobuf.Any;
import com.google.protobuf.InvalidProtocolBufferException;
import com.swifttech.*;
import com.swifttech.beneficiary.entity.BeneficiaryEntity;
import com.swifttech.beneficiary.service.BeneficiaryService;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.List;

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

    @Override
    public void getBeneficiaries(com.swifttech.EmptyRequest request,
                                 io.grpc.stub.StreamObserver<com.swifttech.GlobalResponse> responseObserver) {
        List<BeneficiaryEntity> beneficiaryEntities = beneficiaryService.getBeneficiaries();

        List<Beneficiary> beneficiaries = beneficiaryEntities.stream()
                .map(e -> Beneficiary.newBuilder()
                        .setEmail(e.getEmail())
                        .setName(e.getName())
                        .setPassword(e.getPassword())
                        .build())
                .toList();
        BeneficiaryList beneficiaryList = BeneficiaryList.newBuilder()
                .addAllBeneficiaries(beneficiaries)
                .build();

        Any anyPackedBeneficiaryList = Any.pack(beneficiaryList);

        GlobalResponse globalResponse = GlobalResponse.newBuilder()
                .setData(anyPackedBeneficiaryList)
                .setMessage("beneficiary fetch success.")
                .build();

        responseObserver.onNext(globalResponse);
        responseObserver.onCompleted();
    }
}
