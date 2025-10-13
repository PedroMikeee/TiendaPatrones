package repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;

import model.core.Item;

/**
 * Repositorio en memoria para los Items del carrito.
 * Responsable del almacenamiento y operaciones básicas sobre la colección.
 */
public class CartRepository {

    private final List<Item> items = new ArrayList<>();

    /** Agrega un ítem (producto, bundle o decorado) al carrito. */
    public void add(Item item) {
        if (item == null) throw new IllegalArgumentException("El item no puede ser null.");
        items.add(item);
    }

    /**
     * Reemplaza el último ítem del carrito por su versión decorada.
     * Recibe una factory (Item -> Item) que envuelve el ítem con un Decorator.
     */
    public void decorateLast(Function<Item, Item> decoratorFactory) {
        if (items.isEmpty()) throw new IllegalStateException("Carrito vacío, no hay ítems para decorar.");
        if (decoratorFactory == null) throw new IllegalArgumentException("decoratorFactory no puede ser null.");

        Item last = items.remove(items.size() - 1);
        Item decorated = decoratorFactory.apply(last);
        if (decorated == null) throw new IllegalStateException("El decorador produjo un item null.");
        items.add(decorated);
    }

    /** Imprime un recibo sencillo en consola (útil para depuración o modo CLI). */
    public void printReceipt() {
        System.out.println("=== Carrito ===");
        double total = 0.0;
        for (Item it : items) {
            it.print("");
            System.out.printf("  -> %s : $%.2f%n%n", it.getName(), it.getPrice());
            total += it.getPrice();
        }
        System.out.printf("TOTAL: $%.2f%n", total);
    }

    /** Calcula el total actual del carrito. */
    public double total() {
        return items.stream().mapToDouble(Item::getPrice).sum();
    }

    /** Devuelve una vista inmodificable de los ítems (para poblar la UI). */
    public List<Item> items() {
        return Collections.unmodifiableList(items);
    }

    /** Elimina todos los ítems del carrito (útil en tests o reinicio). */
    public void clear() {
        items.clear();
    }

    /** Cantidad de ítems en el carrito. */
    public int size() {
        return items.size();
    }
}
