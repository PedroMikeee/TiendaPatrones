package model.decorator;

import model.core.Item;

/**
 * Decorador concreto que agrega una garantía extendida
 * aumentando el precio del ítem en un porcentaje definido.
 */
public class ExtendedWarranty extends ItemDecorator {

    private final double warrantyPct; // porcentaje adicional (por ejemplo, 0.08 = 8%)

    public ExtendedWarranty(Item inner, double warrantyPct) {
        super(inner);
        if (warrantyPct < 0) {
            throw new IllegalArgumentException("El porcentaje de garantía no puede ser negativo.");
        }
        this.warrantyPct = warrantyPct;
    }

    @Override
    public double getPrice() {
        // El precio total se incrementa en un porcentaje
        return inner.getPrice() * (1.0 + warrantyPct);
    }

    @Override
    public String getName() {
        return inner.getName() + " + Garantía Extendida";
    }

    @Override
    public void print(String indent) {
        System.out.printf("%s Garantía Extendida (+%.0f%%)%n", indent, warrantyPct * 100);
        inner.print(indent + "  ");
    }

    public double getWarrantyPct() {
        return warrantyPct;
    }
}
