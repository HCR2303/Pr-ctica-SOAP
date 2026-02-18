package com.ebac.modulo65;

import com.ebac.modulo65soap.entidad.EntidadRequest;
import com.ebac.modulo65soap.entidad.EntidadResponse;
import jakarta.xml.ws.Response;
import org.springframework.stereotype.Component;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
@Component
public class EntidadEndpoint {
    private static final String NAMESPACE_URI = "http://modulo65SOAP.ebac.com/entidad";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "entidadRequest")
    @ResponsePayload
    public EntidadResponse habla(@RequestPayload EntidadRequest request) {
        EntidadResponse response = new EntidadResponse();
        response.setHabla("Ajua!!!, " + request.getNombreEntidad() + "!");
        return response;
    }
}
