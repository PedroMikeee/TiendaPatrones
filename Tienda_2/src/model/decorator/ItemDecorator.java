package model.decorator;

import model.core.Item;

/**
 * Clase abstracta base para los decoradores del patrón Decorator.
 *
 * Define una referencia protegida al Item decorado (inner)
 * y delega las operaciones básicas de nombre, precio e impresión.
 *
 * Los decoradores concretos (GiftWrap, ExtendedWarranty, ExpressShipping)
 * extienden esta clase para agregar comportamiento adicional.
 */
public abstract class ItemDecorator implements Item {

    protected final Item inner; // referencia al ítem original decorado

    public ItemDecorator(Item inner) {
        if (inner == null) {
            throw new IllegalArgumentException("El item interno no puede ser null.");
        }
        this.inner = inner;
    }

    @Override
    public String getName() {
        return inner.getName();
    }

    @Override
    public double getPrice() {
        return inner.getPrice();
    }

    @Override
    public void print(String indent) {
        inner.print(indent);
    }

    /** Devuelve el ítem original decorado. */
    public Item getInner() {
        return inner;
    }
}
