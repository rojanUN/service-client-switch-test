package com.swifttech.customer.config;

import com.swifttech.BeneficiaryServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class GrpcClientConfig {

    @Value("${service.url.grpc.beneficiary.address}")
    private String address;

    @Value("${service.url.grpc.beneficiary.port}")
    private int port;

    @Bean
    public ManagedChannel beneficiaryChannel() {
        return ManagedChannelBuilder.forAddress(address, port)
                .usePlaintext()
                .build();
    }

    @Bean
    public BeneficiaryServiceGrpc.BeneficiaryServiceBlockingStub beneficiaryServiceBlockingStub(ManagedChannel beneficiaryChannel) {
        return BeneficiaryServiceGrpc.newBlockingStub(beneficiaryChannel);
    }

}
