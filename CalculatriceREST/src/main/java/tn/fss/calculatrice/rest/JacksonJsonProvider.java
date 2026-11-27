package tn.fss.calculatrice.rest;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.MultivaluedMap;
import jakarta.ws.rs.ext.MessageBodyWriter;
import jakarta.ws.rs.ext.Provider;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/**
 * Fournisseur JAX-RS (@Provider) qui convertit les objets Java en JSON
 * avec Jackson (ex : Operation -> {"operation":"addition",...}).
 * Il est detecte automatiquement par Jersey (scan des classes).
 */
@Provider
@Produces(MediaType.APPLICATION_JSON)
public class JacksonJsonProvider implements MessageBodyWriter<Object> {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public boolean isWriteable(Class<?> type, Type genericType,
                               Annotation[] annotations, MediaType mediaType) {
        return MediaType.APPLICATION_JSON_TYPE.isCompatible(mediaType)
                && !String.class.equals(type);
    }

    @Override
    public void writeTo(Object o, Class<?> type, Type genericType, Annotation[] annotations,
                        MediaType mediaType, MultivaluedMap<String, Object> headers,
                        OutputStream out) throws IOException, WebApplicationException {
        mapper.writeValue(out, o);
    }
}
