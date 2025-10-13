package model.product;

import java.util.HashMap;
import java.util.Map;

import model.core.Item;
import model.flyweight.ProductType;

/**
 * Clase StoreProduct (Leaf del patrón Composite).
 *
 * Representa un producto individual en la tienda, que utiliza
 * un ProductType (Flyweight) para sus datos intrínsecos
 * y almacena solo los datos extrínsecos (SKU, cantidad, color, etc.).
 */
public class StoreProduct implements Item {

    private final String sku;                     // identificador único del producto en inventario
    private final int quantity;                   // cantidad de unidades de este producto
    private final Map<String, String> options;    // atributos extrínsecos (color, talla, etc.)
    private final ProductType type;               // datos intrínsecos compartidos (Flyweight)

    /**
     * Crea un nuevo producto concreto en la tienda.
     *
     * @param sku identificador único del producto
     * @param quantity cantidad de unidades
     * @param options mapa de atributos adicionales (color, talla, etc.)
     * @param type referencia al ProductType compartido
     */
    public StoreProduct(String sku, int quantity, Map<String, String> options, ProductType type) {
        if (type == null) {
            throw new IllegalArgumentException("El tipo de producto (ProductType) no puede ser nulo.");
        }
        this.sku = sku != null ? sku : "";
        this.quantity = Math.max(quantity, 1);
        this.options = new HashMap<>(options != null ? options : Map.of());
        this.type = type;
    }

    @Override
    public String getName() {
        String opt = options.isEmpty() ? "" : " " + options;
        return type.brand() + " " + type.model() + opt + " (x" + quantity + ")";
    }

    @Override
    public double getPrice() {
        return type.basePrice() * quantity;
    }

    @Override
    public void print(String indent) {
        System.out.printf("%s- %s : $%.2f%n", indent, getName(), getPrice());
    }

    // -------- Getters útiles --------

    public String getSku() {
        return sku;
    }

    public int getQuantity() {
        return quantity;
    }

    public Map<String, String> getOptions() {
        return Map.copyOf(options);
    }

    public ProductType getType() {
        return type;
    }
}
