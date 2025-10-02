package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Builder: asegura consistencia del Order. */
public class SimpleOrderBuilder implements OrderBuilder {
    private String customerName;
    private String address;
    private String paymentMethod;
    private final List<OrderItem> items = new ArrayList<>();

    @Override public OrderBuilder customer(String name) { this.customerName = name; return this; }
    @Override public OrderBuilder address(String address) { this.address = address; return this; }
    @Override public OrderBuilder paymentMethod(String method) { this.paymentMethod = method; return this; }
    @Override public OrderBuilder addItem(Product product, int quantity) { items.add(new OrderItem(product, quantity)); return this; }

    @Override public Order build() {
        if (customerName == null || address == null || paymentMethod == null) throw new IllegalStateException("Datos de cliente/pago incompletos");
        if (items.isEmpty()) throw new IllegalStateException("Pedido sin items");
        BigDecimal total = items.stream().map(OrderItem::subtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
        return new Order(customerName, address, paymentMethod, items, total, LocalDateTime.now());
    }

    @Override public void reset() { customerName = null; address = null; paymentMethod = null; items.clear(); }
}