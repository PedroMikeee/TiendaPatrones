package model;

import java.math.BigDecimal;
import java.util.Objects;

/** Línea de carrito/pedido. */
public final class OrderItem {
    private final Product product;
    private final int quantity;

    public OrderItem(Product product, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Cantidad inválida");
        this.product = Objects.requireNonNull(product);
        this.quantity = quantity;
    }
    public Product product() { return product; }
    public int quantity() { return quantity; }
    public BigDecimal subtotal() { return product.price().multiply(BigDecimal.valueOf(quantity)); }
}
