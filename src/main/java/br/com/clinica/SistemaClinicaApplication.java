package br.com.clinica;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class SistemaClinicaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SistemaClinicaApplication.class, args);
	}

}