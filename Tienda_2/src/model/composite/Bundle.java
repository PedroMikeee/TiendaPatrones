package model.composite;

import java.util.ArrayList;
import java.util.List;

import model.core.Item;

/**
 * Clase Bundle (Componente Compuesto del patrón Composite).
 * Permite agrupar varios Item (productos o bundles) para formar combos o paquetes.
 */
public class Bundle implements Item {

    private final String name;
    private final List<Item> children = new ArrayList<>();
    private double percentageDiscount = 0.0; // descuento (0.10 = 10%)

    public Bundle(String name) {
        this.name = name;
    }

    /** Agrega un Item (producto o sub-bundle) al combo. */
    public Bundle add(Item item) {
        children.add(item);
        return this;
    }

    /** Define un porcentaje de descuento para el total del bundle. */
    public Bundle discount(double pct) {
        if (pct < 0 || pct > 1) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 1.");
        }
        this.percentageDiscount = pct;
        return this;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        double total = 0.0;
        for (Item child : children) {
            total += child.getPrice();
        }
        return total * (1.0 - percentageDiscount);
    }

    @Override
    public void print(String indent) {
        System.out.printf("%s+ Bundle %s (desc %.0f%%): $%.2f%n",
                indent, name, percentageDiscount * 100, getPrice());
        for (Item it : children) {
            it.print(indent + "  ");
        }
    }

    /** Obtiene los hijos del bundle (solo lectura). */
    public List<Item> getChildren() {
        return List.copyOf(children);
    }

    /** Devuelve el descuento actual aplicado al bundle. */
    public double getDiscount() {
        return percentageDiscount;
    }
}
