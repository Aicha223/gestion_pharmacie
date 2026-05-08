package gestion_phramcie.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import gestion_phramcie.entity.Pharmacie;
import gestion_phramcie.repository.PharmacieRepository;

@Configuration
public class InitPharmacie {

    @Bean
    @Profile({"dev", "test"})
    CommandLineRunner init(PharmacieRepository repository) {
        return args -> {
            String Aicha;
            String Adress;
            String Telephone;
            String Email;
            repository.save(new Pharmacie(
                Aicha="Pharmacie Centrale",
                Adress="Dakar",
                Telephone="775029049",
                Email="a.sadio642@gmail.com"
            ));
        };
    }
}
