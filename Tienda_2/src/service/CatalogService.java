package service;

import java.util.Map;
import java.util.Set;

import model.flyweight.ProductType;
import repository.CatalogRepository;

/**
 * Servicio de catálogo: orquesta el registro y consulta de tipos de producto (Flyweight).
 * Mantiene la lógica de negocio mínima y delega la persistencia en CatalogRepository.
 */
public class CatalogService {

    private final CatalogRepository repo;

    public CatalogService(CatalogRepository repo) {
        this.repo = repo;
    }

    /**
     * Carga un catálogo de ejemplo para la demo/inicio de la app.
     * Usa addType(...) que además registra la key para poder listarla en UI.
     */
    public void ensureSampleCatalog() {
        addType("LAPTOP-ULTRA-16-512", "Acme", "UltraBook 14", "img-101",
                Map.of("RAM","16GB","SSD","512GB"), 3200.00);

        addType("MON-27-240HZ", "ViewMax", "ProGaming", "img-220",
                Map.of("Hz","240","Tamaño","27\""), 1200.00);
    }

    /**
     * Registra (o reutiliza) un ProductType en el catálogo.
     * Además deja la key rastreada para listarla en la UI.
     */
    public ProductType addType(String key, String brand, String model, String imageId,
                               Map<String,String> specs, double basePrice) {
        return repo.addTypeTracked(key, brand, model, imageId, specs, basePrice);
    }

    /** Verifica si existe un tipo por su key. */
    public boolean exists(String key) {
        return repo.exists(key);
    }

    /** Obtiene un tipo por su key (lanza excepción si no existe). */
    public ProductType get(String key) {
        return repo.get(key);
    }

    /** Cantidad total de tipos registrados. */
    public int count() {
        return repo.count();
    }

    /** Lista inmutable de keys (solo si se usa addTypeTracked). */
    public Set<String> listKeys() {
        return repo.listKeys();
    }

    /** Limpia catálogo y registro de keys (útil para tests o reinicio). */
    public void clear() {
        repo.clearTracked();
    }
}
