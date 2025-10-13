package model.core;

/**
 * Interfaz base del patrón Composite.
 * Representa cualquier elemento vendible de la tienda:
 * productos individuales (Leaf), combos (Composite) o decoradores (Decorator).
 */
public interface Item {

    /**
     * Devuelve el nombre descriptivo del ítem (producto, combo, etc.).
     */
    String getName();

    /**
     * Devuelve el precio total del ítem.
     */
    double getPrice();

    /**
     * Imprime el ítem en consola con sangría (indentación),
     * útil para mostrar la estructura jerárquica de bundles.
     */
    void print(String indent);
}
