package model.decorator;

import model.core.Item;

/**
 * Decorador concreto que agrega un costo fijo de envío exprés
 * al precio total del ítem que envuelve.
 */
public class ExpressShipping extends ItemDecorator {

    private final double flatFee; // costo adicional fijo del envío exprés

    public ExpressShipping(Item inner, double flatFee) {
        super(inner);
        this.flatFee = flatFee;
    }

    @Override
    public double getPrice() {
        return inner.getPrice() + flatFee;
    }

    @Override
    public String getName() {
        return inner.getName() + " + Envío Exprés";
    }

    @Override
    public void print(String indent) {
        System.out.printf("%s Envío Exprés (+$%.2f)%n", indent, flatFee);
        inner.print(indent + "  ");
    }

    public double getFlatFee() {
        return flatFee;
    }
}
