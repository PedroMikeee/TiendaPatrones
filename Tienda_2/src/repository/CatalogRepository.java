package repository;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import model.flyweight.ProductType;
import model.flyweight.ProductTypeFactory;

/**
 * Repositorio del catálogo de tipos de producto (Flyweight).
 *
 * Delegamos la persistencia en memoria en ProductTypeFactory (caché estática).
 * Este repositorio provee una interfaz clara para la capa de servicio.
 */
public class CatalogRepository {

    /**
     * Registra (o reutiliza) un tipo de producto en el catálogo.
     * Si ya existe la key, se devuelve/reutiliza el mismo ProductType.
     */
    public ProductType addType(String key, String brand, String model, String imageId,
                               Map<String,String> specs, double basePrice) {
        return ProductTypeFactory.get(key, brand, model, imageId, specs, basePrice);
    }

    /**
     * Obtiene un tipo de producto por su key.
     * Lanza IllegalArgumentException si no existe.
     */
    public ProductType get(String key) {
        return ProductTypeFactory.find(key)
                .orElseThrow(() -> new IllegalArgumentException("Tipo no existe: " + key));
    }

    /**
     * Obtiene un tipo de producto opcionalmente (sin excepción).
     */
    public Optional<ProductType> find(String key) {
        return ProductTypeFactory.find(key);
    }

    /**
     * Verifica si existe un tipo registrado con esa key.
     */
    public boolean exists(String key) {
        return ProductTypeFactory.exists(key);
    }

    /**
     * Cantidad de tipos registrados (útil para diagnósticos o UI).
     */
    public int count() {
        return ProductTypeFactory.count();
    }

    /**
     * Limpia todo el catálogo (solo para pruebas o reinicio controlado).
     */
    public void clear() {
        ProductTypeFactory.clear();
    }

    // -------- Métodos opcionales para la UI --------

    /**
     * Lista todas las keys registradas actualmente.*/
    private final java.util.Set<String> keys = new java.util.HashSet<>();

    /** Versión que guarda la key localmente para poder listarla en la UI. */
    public ProductType addTypeTracked(String key, String brand, String model, String imageId,
                                      Map<String,String> specs, double basePrice) {
        ProductType pt = addType(key, brand, model, imageId, specs, basePrice);
        keys.add(key);
        return pt;
    }

    /** Devuelve un conjunto inmutable de keys conocidas (para poblar combos en la UI). */
    public Set<String> listKeys() {
        return java.util.Collections.unmodifiableSet(keys);
    }

    /** Elimina el registro local de keys y la caché global de ProductType. */
    public void clearTracked() {
        keys.clear();
        clear();
    }

}
