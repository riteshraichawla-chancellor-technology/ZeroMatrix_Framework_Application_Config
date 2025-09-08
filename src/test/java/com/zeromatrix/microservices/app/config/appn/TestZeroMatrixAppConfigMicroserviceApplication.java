package com.zeromatrix.microservices.api.gateway.appn;

import org.springframework.boot.SpringApplication;

public class TestZeroMatrixAppConfigMicroserviceApplication {

	public static void main(String[] args) {
		SpringApplication.from(ZeroMatrixAppConfigMicroserviceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
