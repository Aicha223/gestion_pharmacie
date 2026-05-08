package gestion_phramcie.isept.sn.gestion_pharmacie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "gestion_phramcie")
@EnableJpaRepositories(basePackages = "gestion_phramcie.repository")
public class GestionPharmacieApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionPharmacieApplication.class, args);
	}

}
