package com.empresa.recomendacion.infraestructura.repositories;

import com.empresa.recomendacion.dominio.entidades.Recomendacion;
import com.empresa.recomendacion.dominio.interfaces.IRecomendacionRepository;
import com.empresa.recomendacion.infraestructura.mapping.RecomendacionMapping;
import com.empresa.recomendacion.infraestructura.models.RecomendacionModel;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

/**
 * CAPA: INFRAESTRUCTURA — Repositories
 * CU-04 (RF10)
 */
@ApplicationScoped
public class RecomendacionRepository implements IRecomendacionRepository {

    @PersistenceContext(unitName = "cu-venta-pu")
    private EntityManager em;

    @Override
    @Transactional
    public void guardar(Recomendacion recomendacion) {
        RecomendacionModel model = RecomendacionMapping.toModel(recomendacion);
        em.persist(model);
    }

    @Override
    public Recomendacion obtenerPorId(Integer id) {
        RecomendacionModel model = em.find(RecomendacionModel.class, id);
        if (model == null) return null;
        return RecomendacionMapping.toEntity(model);
    }

    @Override
    public List<Recomendacion> listarPendientes() {
        return em.createQuery(
                "SELECT r FROM RecomendacionModel r WHERE r.estado = 'PENDIENTE'",
                RecomendacionModel.class)
                .getResultList()
                .stream()
                .map(RecomendacionMapping::toEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void actualizarEstado(Integer id, String estado, String justificacion) {
        RecomendacionModel model = em.find(RecomendacionModel.class, id);
        if (model != null) {
            model.setEstado(estado);
            model.setJustificacion(justificacion);
            em.merge(model);
        }
    }
}