package cl.duoc.historial_clinico_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class HistorialClinicoServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(HistorialClinicoServiceApplication.class, args);
	}

}
