package com.empresa.recomendacion.presentacion.controllers;

import com.empresa.recomendacion.aplicacion.dtos.RecomendacionDTO;
import com.empresa.recomendacion.aplicacion.servicios.RecomendacionService;
import com.empresa.recomendacion.dominio.entidades.Recomendacion;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/**
 * CAPA: PRESENTACION — Controllers
 * Endpoints REST CU-04 (RF10)
 */
@Path("/recomendaciones")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RecomendacionController {

    @Inject
    private RecomendacionService recomendacionService;

    // ═══════════════════════════════════════
    // POST /recomendaciones/generar
    // ═══════════════════════════════════════
    @POST
    @Path("/generar")
    public Response generar(RecomendacionDTO dto) {
        recomendacionService.generarRecomendacion(dto);
        return Response.status(Response.Status.CREATED)
                .entity("{\"mensaje\": \"Recomendación generada correctamente\"}")
                .build();
    }

    // ═══════════════════════════════════════
    // GET /recomendaciones/{id}
    // ═══════════════════════════════════════
    @GET
    @Path("/{id}")
    public Response obtener(@PathParam("id") Integer id) {
        Recomendacion r = recomendacionService.obtenerPorId(id);
        if (r == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(r).build();
    }

    // ═══════════════════════════════════════
    // GET /recomendaciones/pendientes
    // ═══════════════════════════════════════
    @GET
    @Path("/pendientes")
    public Response listarPendientes() {
        List<Recomendacion> lista = recomendacionService.listarPendientes();
        return Response.ok(lista).build();
    }

    // ═══════════════════════════════════════
    // PUT /recomendaciones/{id}/aprobar
    // ═══════════════════════════════════════
    @PUT
    @Path("/{id}/aprobar")
    public Response aprobar(@PathParam("id") Integer id, RecomendacionDTO dto) {
        recomendacionService.aprobarRecomendacion(id, dto.getJustificacion());
        return Response.ok("{\"mensaje\": \"Recomendación aprobada\"}").build();
    }
}