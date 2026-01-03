package ma.enset.spring_data_rest_accounts.repositories;

import ma.enset.spring_data_rest_accounts.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface ClientRepository extends JpaRepository<Client, Long> {
}
