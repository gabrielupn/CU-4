package com.empresa.recomendacion.dominio.interfaces;

import com.empresa.recomendacion.dominio.entidades.Recomendacion;
import java.util.List;

/**
 * CAPA: DOMINIO — Interfaces
 * CU-04 (RF10)
 */
public interface IRecomendacionRepository {

    void guardar(Recomendacion recomendacion);
    Recomendacion obtenerPorId(Integer idRecomendacion);
    List<Recomendacion> listarPendientes();
    void actualizarEstado(Integer idRecomendacion, String estado, String justificacion);
}