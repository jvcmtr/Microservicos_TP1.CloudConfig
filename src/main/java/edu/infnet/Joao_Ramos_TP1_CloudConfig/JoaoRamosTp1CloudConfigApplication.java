package edu.infnet.Joao_Ramos_TP1_CloudConfig;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class JoaoRamosTp1CloudConfigApplication {

	public static void main(String[] args) {
		SpringApplication.run(JoaoRamosTp1CloudConfigApplication.class, args);
	}

}
