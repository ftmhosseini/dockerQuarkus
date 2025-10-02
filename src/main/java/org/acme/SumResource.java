package org.acme;

import java.util.List;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/sum")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SumResource {

    public static class SumRequest {
        public int number1;
        public int number2;
    }

    @POST
    @Transactional
    public SumResult addNumbers(SumRequest request) {
        SumResult entity = new SumResult();
        entity.number1 = request.number1;
        entity.number2 = request.number2;
        entity.result = request.number1 + request.number2;
        entity.persist();
        return entity;
    }

    @GET
    public List<SumResult> getAll() {
        return SumResult.listAll();
    }
}
