package model.decorator;

import model.core.Item;

/**
 * Decorador concreto que agrega un costo fijo de empaque de regalo
 * al precio total del ítem decorado.
 */
public class GiftWrap extends ItemDecorator {

    private final double wrapCost; // costo fijo del empaque

    public GiftWrap(Item inner, double wrapCost) {
        super(inner);
        if (wrapCost < 0) {
            throw new IllegalArgumentException("El costo del empaque no puede ser negativo.");
        }
        this.wrapCost = wrapCost;
    }

    @Override
    public double getPrice() {
        return inner.getPrice() + wrapCost;
    }

    @Override
    public String getName() {
        return inner.getName() + " + Empaque de Regalo";
    }

    @Override
    public void print(String indent) {
        System.out.printf("%s Empaque de Regalo (+$%.2f)%n", indent, wrapCost);
        inner.print(indent + "  ");
    }

    public double getWrapCost() {
        return wrapCost;
    }
}
