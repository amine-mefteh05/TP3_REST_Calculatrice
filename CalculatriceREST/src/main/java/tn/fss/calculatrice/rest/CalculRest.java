package tn.fss.calculatrice.rest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Map;

import tn.fss.calculatrice.metier.Calculatrice;
import tn.fss.calculatrice.model.Operation;

/**
 * Ressource REST Calculatrice.
 * URI de base : /api/calcul
 */
@Path("/calcul")
@Produces(MediaType.APPLICATION_JSON)
public class CalculRest {

    private final Calculatrice calculatrice = new Calculatrice();

    // GET /api/calcul/addition?a=5&b=3
    @GET
    @Path("/addition")
    public Response addition(@QueryParam("a") Double a, @QueryParam("b") Double b) {
        if (a == null || b == null) return parametresManquants();
        return ok(new Operation("addition", a, b, calculatrice.addition(a, b)));
    }

    // GET /api/calcul/soustraction?a=5&b=3
    @GET
    @Path("/soustraction")
    public Response soustraction(@QueryParam("a") Double a, @QueryParam("b") Double b) {
        if (a == null || b == null) return parametresManquants();
        return ok(new Operation("soustraction", a, b, calculatrice.soustraction(a, b)));
    }

    // GET /api/calcul/multiplication?a=5&b=3
    @GET
    @Path("/multiplication")
    public Response multiplication(@QueryParam("a") Double a, @QueryParam("b") Double b) {
        if (a == null || b == null) return parametresManquants();
        return ok(new Operation("multiplication", a, b, calculatrice.multiplication(a, b)));
    }

    // GET /api/calcul/division?a=6&b=3
    @GET
    @Path("/division")
    public Response division(@QueryParam("a") Double a, @QueryParam("b") Double b) {
        if (a == null || b == null) return parametresManquants();
        try {
            return ok(new Operation("division", a, b, calculatrice.division(a, b)));
        } catch (ArithmeticException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("erreur", e.getMessage()))
                    .build();
        }
    }

    private Response ok(Operation op) {
        return Response.ok(op).build();
    }

    private Response parametresManquants() {
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(Map.of("erreur", "Les parametres a et b sont obligatoires (ex: ?a=5&b=3)"))
                .build();
    }
}
