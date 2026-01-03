package ma.enset.spring_data_rest_accounts.projections;

import ma.enset.spring_data_rest_accounts.entities.Compte;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "slide", types = Compte.class)
public interface ComptProjection {
    double getSolde();
}
