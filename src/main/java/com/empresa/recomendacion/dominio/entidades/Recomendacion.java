package com.empresa.recomendacion.dominio.entidades;

import java.time.LocalDateTime;

/**
 * CAPA: DOMINIO — Entidades
 * CU-04 (RF10) — Patrón Builder
 */
public class Recomendacion {

    private Integer idRecomendacion;
    private Integer idProducto;
    private Integer cantidadOptima;
    private Integer idProveedor;
    private LocalDateTime fechaLimite;
    private String estado;
    private String justificacion;

    private Recomendacion() {}

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Recomendacion r = new Recomendacion();

        public Builder idProducto(Integer id) { r.idProducto = id; return this; }
        public Builder cantidadOptima(Integer c) { r.cantidadOptima = c; return this; }
        public Builder idProveedor(Integer id) { r.idProveedor = id; return this; }
        public Builder fechaLimite(LocalDateTime f) { r.fechaLimite = f; return this; }
        public Builder justificacion(String j) { r.justificacion = j; return this; }
        public Recomendacion build() { r.estado = "PENDIENTE"; return r; }
    }

    public Integer getIdRecomendacion() { return idRecomendacion; }
    public Integer getIdProducto() { return idProducto; }
    public Integer getCantidadOptima() { return cantidadOptima; }
    public Integer getIdProveedor() { return idProveedor; }
    public LocalDateTime getFechaLimite() { return fechaLimite; }
    public String getEstado() { return estado; }
    public String getJustificacion() { return justificacion; }
}