package com.swifttech.customer.config;

import com.swifttech.BeneficiaryServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GrpcClientConfig {

    //TODO: parse this value correctly without hardcoding the values.
    @Value("${service.url.beneficiary}")
    private String beneficiaryBaseUrl;

    @Bean
    public ManagedChannel beneficiaryChannel() {
        return ManagedChannelBuilder.forAddress("localhost", 9090)
                .usePlaintext()
                .build();
    }

    @Bean
    public BeneficiaryServiceGrpc.BeneficiaryServiceBlockingStub beneficiaryServiceBlockingStub(ManagedChannel beneficiaryChannel) {
        return BeneficiaryServiceGrpc.newBlockingStub(beneficiaryChannel);
    }

}
