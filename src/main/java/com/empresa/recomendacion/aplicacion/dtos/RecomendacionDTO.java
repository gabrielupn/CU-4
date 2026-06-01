package com.empresa.recomendacion.aplicacion.dtos;

import java.time.LocalDateTime;

/**
 * CAPA: APLICACION — DTOs
 * CU-04 (RF10)
 */
public class RecomendacionDTO {

    private Integer idProducto;
    private Integer cantidadOptima;
    private Integer idProveedor;
    private LocalDateTime fechaLimite;
    private String estado;
    private String justificacion;

    // Getters y Setters
    public Integer getIdProducto() { return idProducto; }
    public void setIdProducto(Integer id) { this.idProducto = id; }

    public Integer getCantidadOptima() { return cantidadOptima; }
    public void setCantidadOptima(Integer c) { this.cantidadOptima = c; }

    public Integer getIdProveedor() { return idProveedor; }
    public void setIdProveedor(Integer id) { this.idProveedor = id; }

    public LocalDateTime getFechaLimite() { return fechaLimite; }
    public void setFechaLimite(LocalDateTime f) { this.fechaLimite = f; }

    public String getEstado() { return estado; }
    public void setEstado(String e) { this.estado = e; }

    public String getJustificacion() { return justificacion; }
    public void setJustificacion(String j) { this.justificacion = j; }
}