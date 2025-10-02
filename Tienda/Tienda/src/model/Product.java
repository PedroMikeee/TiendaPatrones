package model;

import java.math.BigDecimal;
import java.util.Objects;

/** Prototipo de catálogo: inmutable. */
public class Product implements Prototype<Product> {
    public enum Category { ELECTRONICS, CLOTHING }

    private final String id;
    private final String name;
    private final Category category;
    private final BigDecimal price;

    public Product(String id, String name, Category category, BigDecimal price) {
        if (price.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("Precio negativo");
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        this.category = Objects.requireNonNull(category);
        this.price = Objects.requireNonNull(price);
    }

    public String id() { return id; }
    public String name() { return name; }
    public Category category() { return category; }
    public BigDecimal price() { return price; }

    /** Clona a un clon editable para personalización sin tocar el prototipo. */
    @Override public Product copy() { return new EditableProduct(this); }

    @Override public String toString() { return name + " - $" + price; }
}