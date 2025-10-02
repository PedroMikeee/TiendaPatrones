package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Pedido final, inmutable. */
public final class Order {
    private final String customerName;
    private final String address;
    private final String paymentMethod;
    private final List<OrderItem> items;
    private final BigDecimal total;
    private final LocalDateTime createdAt;

    Order(String customerName, String address, String paymentMethod, List<OrderItem> items, BigDecimal total, LocalDateTime createdAt) {
        this.customerName = Objects.requireNonNull(customerName);
        this.address = Objects.requireNonNull(address);
        this.paymentMethod = Objects.requireNonNull(paymentMethod);
        this.items = List.copyOf(items);
        this.total = Objects.requireNonNull(total);
        this.createdAt = Objects.requireNonNull(createdAt);
    }

    public String customerName() { return customerName; }
    public String address() { return address; }
    public String paymentMethod() { return paymentMethod; }
    public List<OrderItem> items() { return Collections.unmodifiableList(items); }
    public BigDecimal total() { return total; }
    public LocalDateTime createdAt() { return createdAt; }

    @Override public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pedido de ").append(customerName).append("\n")
                .append("Dirección: ").append(address).append("\n")
                .append("Pago: ").append(paymentMethod).append("\n")
                .append("Fecha: ").append(createdAt).append("\n")
                .append("Items:\n");
        for (OrderItem it : items) {
            sb.append(" - ").append(it.product().name()).append(" x ").append(it.quantity())
                    .append(" = $").append(it.subtotal()).append("\n");
        }
        sb.append("Total: $").append(total);
        return sb.toString();
    }
}