package view.dto;

import java.util.Map;

/**
 * DTO para agregar un nuevo tipo de producto (ProductType) al catálogo.
 * Se usa en CatalogController -> CatalogService -> CatalogRepository.
 */
public record AddProductRequest(
        String key,                   // Identificador único (ej: "LAPTOP-ULTRA-16-512")
        String brand,                 // Marca del producto (ej: "Acme")
        String model,                 // Modelo (ej: "UltraBook 14")
        String imageId,               // ID o nombre del recurso gráfico (opcional)
        Map<String, String> specs,    // Especificaciones técnicas (RAM, SSD, etc.)
        double basePrice              // Precio base del tipo de producto
) {}
