package model;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Clon editable: permite cambiar nombre/precio/opciones sobre la copia. */
public class EditableProduct extends Product {
    private String nameOverride;
    private BigDecimal priceOverride;
    private final Map<String, String> options = new LinkedHashMap<>();

    public EditableProduct(Product proto) { super(proto.id(), proto.name(), proto.category(), proto.price()); }

    public EditableProduct setName(String name) { this.nameOverride = Objects.requireNonNull(name); return this; }
    public EditableProduct setPrice(BigDecimal newPrice) {
        if (newPrice.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("Precio negativo");
        this.priceOverride = Objects.requireNonNull(newPrice); return this;
    }
    public EditableProduct setOption(String key, String value) {
        options.put(Objects.requireNonNull(key), Objects.requireNonNull(value)); return this;
    }
    public Map<String, String> options() { return java.util.Collections.unmodifiableMap(options); }

    @Override public String name() { return nameOverride != null ? nameOverride : super.name(); }
    @Override public BigDecimal price() { return priceOverride != null ? priceOverride : super.price(); }

    @Override public Product copy() {
        EditableProduct cp = new EditableProduct(this);
        if (nameOverride != null) cp.setName(nameOverride);
        if (priceOverride != null) cp.setPrice(priceOverride);
        options.forEach(cp::setOption);
        return cp;
    }
}
