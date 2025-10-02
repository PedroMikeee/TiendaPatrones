package model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ElectronicsFactory implements ProductFactory {
    public enum ElectronicsType { PHONE, LAPTOP }

    private final Map<ElectronicsType, Product> prototypes = Map.of(
            ElectronicsType.PHONE, new Product("ELEC-PHONE", "Smartphone 6.5\"",
                                                 Product.Category.ELECTRONICS,
                                                 new BigDecimal("699.99")),
            ElectronicsType.LAPTOP, new Product("ELEC-LAPTOP", "Laptop 14\" i5",
                                                 Product.Category.ELECTRONICS,
                                                 new BigDecimal("999.00"))
    );

    @Override
    public Product.Category category() {
        return Product.Category.ELECTRONICS;
    }
    @Override
    public List<Product> listProducts() {
        return new ArrayList<>(prototypes.values());
    }
    @Override
    public Product create(String typeCode) {
        return prototypes.get(ElectronicsType.valueOf(typeCode)).copy();
    }
}