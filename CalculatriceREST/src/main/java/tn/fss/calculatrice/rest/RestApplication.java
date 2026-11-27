package tn.fss.calculatrice.rest;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * Configuration JAX-RS : toutes les ressources REST sont exposees sous /api.
 * Exemple : http://localhost:8080/CalculatriceREST/api/calcul/addition?a=5&b=3
 */
@ApplicationPath("/api")
public class RestApplication extends Application {
}
