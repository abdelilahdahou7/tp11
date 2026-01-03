package ma.enset.spring_data_rest_accounts;

import ma.enset.spring_data_rest_accounts.entities.Client;
import ma.enset.spring_data_rest_accounts.entities.Compte;
import ma.enset.spring_data_rest_accounts.entities.TypeCompte;
import ma.enset.spring_data_rest_accounts.repositories.ClientRepository;
import ma.enset.spring_data_rest_accounts.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.stream.Stream;

@SpringBootApplication
public class RestApplication {
    public static void main(String[] args) {
        SpringApplication.run(RestApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository, ClientRepository clientRepository) {
        return args -> {
            try {
                Client c1 = clientRepository.save(new Client(null, "Abdelilah", "abdelilah@gmail.com", null));
                Client c2 = clientRepository.save(new Client(null, "Abdelilah", "abdelilah@gmail.com", null));

                compteRepository.save(new Compte(null, Math.random() * 5000, new Date(), TypeCompte.EPARGNE, c1));
                compteRepository.save(new Compte(null, Math.random() * 5000, new Date(), TypeCompte.COURANT, c1));
                compteRepository.save(new Compte(null, Math.random() * 5000, new Date(), TypeCompte.EPARGNE, c2));

                compteRepository.findAll().forEach(c -> System.out.println(c.toString()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }
}
