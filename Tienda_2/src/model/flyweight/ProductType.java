package model.flyweight;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Clase Flyweight que contiene los datos intrínsecos (compartidos)
 * de un tipo de producto, como marca, modelo, especificaciones
 * e imagen de referencia.
 *
 * Estos datos no cambian entre instancias iguales del mismo tipo
 * y se reutilizan mediante la fábrica ProductTypeFactory.
 */
public final class ProductType {

    private final String brand;
    private final String model;
    private final String imageId;
    private final Map<String, String> specs;
    private final double basePrice;

    /**
     * Crea un nuevo tipo de producto con sus datos intrínsecos.
     */
    public ProductType(String brand, String model, String imageId,
                       Map<String, String> specs, double basePrice) {
        if (brand == null || model == null) {
            throw new IllegalArgumentException("La marca y el modelo no pueden ser nulos.");
        }
        this.brand = brand;
        this.model = model;
        this.imageId = imageId != null ? imageId : "";
        this.specs = Collections.unmodifiableMap(new HashMap<>(specs));
        this.basePrice = basePrice;
    }

    public String brand() { return brand; }
    public String model() { return model; }
    public String imageId() { return imageId; }
    public Map<String, String> specs() { return specs; }
    public double basePrice() { return basePrice; }

    @Override
    public String toString() {
        return brand + " " + model + " ($" + basePrice + ")";
    }
}
