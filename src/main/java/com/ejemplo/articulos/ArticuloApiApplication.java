package com.ejemplo.articulos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la API REST de artículos.
 *
 * <p>El controlador recibe las peticiones HTTP, el servicio organiza las
 * operaciones, el repositorio accede a MySQL y el modelo Articulo representa
 * los datos guardados.</p>
 */
@SpringBootApplication // Activa Spring Boot y detecta los componentes de este paquete y sus subpaquetes.
public class ArticuloApiApplication {

    public static void main(String[] args) {
        // Inicia el contexto de Spring y el servidor web integrado para atender la API.
        SpringApplication.run(ArticuloApiApplication.class, args);
    }
}
