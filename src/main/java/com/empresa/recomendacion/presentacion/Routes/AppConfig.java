package com.empresa.recomendacion.presentacion.routes;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * CAPA: PRESENTACION — Routes
 * Configuración base de JAX-RS
 * Define la ruta raíz de todos los endpoints: /api
 */
@ApplicationPath("/api")
public class AppConfig extends Application {
    // Jakarta EE escanea y registra los @Path automáticamente
}