package com.miapp.contactos.web;

import com.miapp.contactos.dto.VueloDTO;
import com.miapp.contactos.model.Vuelo;
import com.miapp.contactos.service.VueloService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import java.util.stream.Collectors;

@Path("/vuelos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VueloResource {

    @Inject
    private VueloService servicio;

    @GET
    public List<VueloDTO> listar() {
        return servicio.listarTodos()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private VueloDTO toDTO(Vuelo v) {
        return new VueloDTO(
                v.getId(),
                v.getNumeroVuelo(),
                v.getCompania(),
                v.getAvion(),
                v.getCiudadOrigen(),
                v.getAeropuertoOrigen(),
                v.getCiudadDestino(),
                v.getAeropuertoDestino(),
                v.getTerminal(),
                v.getPuerta(),
                v.getHoraSalida() != null ? v.getHoraSalida().toString() : "",
                v.getHoraLlegada() != null ? v.getHoraLlegada().toString() : ""
        );
    }
}