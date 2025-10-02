package model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ClothingFactory implements ProductFactory {
    public enum ClothingType { SHIRT, JEANS }

    private final Map<ClothingType, Product> prototypes = Map.of(
            ClothingType.SHIRT, new Product("CLOT-SHIRT", "Camisa Oxford",
                                             Product.Category.CLOTHING,
                                             new BigDecimal("39.90")),
            ClothingType.JEANS, new Product("CLOT-JEANS", "Jeans Slim",
                                             Product.Category.CLOTHING,
                                             new BigDecimal("59.90"))
    );

    @Override public
    Product.Category category() {
        return Product.Category.CLOTHING;
    }
    @Override
    public List<Product> listProducts() {
        return new ArrayList<>(prototypes.values());
    }
    @Override
    public Product create(String typeCode) {
        return prototypes.get(ClothingType.valueOf(typeCode)).copy();
    }
}