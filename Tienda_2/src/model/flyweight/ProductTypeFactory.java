package model.flyweight;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Fábrica del patrón Flyweight.
 *
 * Se encarga de administrar una caché (pool) de objetos ProductType
 * para evitar la creación repetida de productos con los mismos
 * atributos intrínsecos (marca, modelo, specs, etc.).
 *
 * Cuando se solicita un tipo de producto existente, la fábrica devuelve
 * la misma instancia ya registrada.
 */
public final class ProductTypeFactory {

    // Caché de flyweights identificados por una clave única
    private static final Map<String, ProductType> CACHE = new HashMap<>();

    private ProductTypeFactory() {
        // Evita instanciación directa
    }

    /**
     * Devuelve un ProductType existente si ya está registrado en caché.
     * Si no existe, crea uno nuevo, lo guarda y lo devuelve.
     *
     * @param key       identificador único (por ejemplo, código o modelo)
     * @param brand     marca del producto
     * @param model     modelo del producto
     * @param imageId   id o nombre de imagen
     * @param specs     mapa de especificaciones técnicas
     * @param basePrice precio base del producto
     * @return instancia de ProductType reutilizable
     */
    public static ProductType get(String key, String brand, String model,
                                  String imageId, Map<String, String> specs, double basePrice) {
        return CACHE.computeIfAbsent(key,
                k -> new ProductType(brand, model, imageId, specs, basePrice));
    }

    /**
     * Busca un ProductType en la caché sin crear uno nuevo.
     *
     * @param key identificador único del tipo de producto
     * @return Optional con el ProductType si existe
     */
    public static Optional<ProductType> find(String key) {
        return Optional.ofNullable(CACHE.get(key));
    }

    /**
     * Indica si un tipo de producto ya está registrado.
     */
    public static boolean exists(String key) {
        return CACHE.containsKey(key);
    }

    /**
     * Devuelve la cantidad total de ProductType registrados.
     */
    public static int count() {
        return CACHE.size();
    }

    /**
     * Limpia la caché (útil para pruebas o reinicios del catálogo).
     */
    public static void clear() {
        CACHE.clear();
    }
}
