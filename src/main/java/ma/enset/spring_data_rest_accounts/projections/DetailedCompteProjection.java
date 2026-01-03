package ma.enset.spring_data_rest_accounts.projections;

import ma.enset.spring_data_rest_accounts.entities.Compte;
import ma.enset.spring_data_rest_accounts.entities.TypeCompte;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "details", types = Compte.class)
public interface DetailedCompteProjection {
    double getSolde();

    TypeCompte getType();
}
