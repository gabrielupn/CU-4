package com.empresa.recomendacion.infraestructura.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * CAPA: INFRAESTRUCTURA — Models
 * CU-04 (RF10)
 */
@Entity
@Table(name = "recomendacion_reposicion")
public class RecomendacionModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_recomendacion")
    private Integer idRecomendacion;

    @Column(name = "id_producto", nullable = false)
    private Integer idProducto;

    @Column(name = "cantidad_optima", nullable = false)
    private Integer cantidadOptima;

    @Column(name = "id_proveedor", nullable = false)
    private Integer idProveedor;

    @Column(name = "fecha_limite", nullable = false)
    private LocalDateTime fechaLimite;

    @Column(name = "estado", length = 50)
    private String estado;

    @Column(name = "justificacion")
    private String justificacion;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    public Integer getIdRecomendacion() { return idRecomendacion; }
    public void setIdRecomendacion(Integer id) { this.idRecomendacion = id; }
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
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime f) { this.fechaCreacion = f; }
}