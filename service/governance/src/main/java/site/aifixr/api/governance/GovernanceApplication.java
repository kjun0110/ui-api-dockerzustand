package site.aifixr.api.governance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class GovernanceApplication {

	public static void main(String[] args) {
		SpringApplication.run(GovernanceApplication.class, args);
	}

}
