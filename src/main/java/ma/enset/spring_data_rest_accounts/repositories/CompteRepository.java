package ma.enset.spring_data_rest_accounts.repositories;

import ma.enset.spring_data_rest_accounts.entities.Compte;
import ma.enset.spring_data_rest_accounts.entities.TypeCompte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import java.util.List;

@RepositoryRestResource
public interface CompteRepository extends JpaRepository<Compte, Long> {
    @RestResource(path = "/byType")
    List<Compte> findByType(@Param("type") TypeCompte type);
}
