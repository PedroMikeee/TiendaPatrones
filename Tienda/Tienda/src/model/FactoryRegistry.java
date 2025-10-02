package model;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Singleton: registro global de fábricas por categoría. */
public final class FactoryRegistry {
    private static final FactoryRegistry INSTANCE = new FactoryRegistry();
    private final EnumMap<Product.Category, ProductFactory> factories = new EnumMap<>(Product.Category.class);

    private FactoryRegistry() {
        factories.put(Product.Category.ELECTRONICS, new ElectronicsFactory());
        factories.put(Product.Category.CLOTHING, new ClothingFactory());
    }
    public static FactoryRegistry getInstance() { return INSTANCE; }
    public List<Product.Category> categories() { return List.copyOf(factories.keySet()); }
    public ProductFactory factoryOf(Product.Category category) { return factories.get(category); }

    public Map<String, String> typeCodesByCategory(Product.Category category) {
        ProductFactory f = factories.get(category);
        Map<String, String> map = new LinkedHashMap<>();
        if (f instanceof ElectronicsFactory) {
            for (ElectronicsFactory.ElectronicsType t : ElectronicsFactory.ElectronicsType.values())
                map.put(switchName(t.name()), t.name());
        } else if (f instanceof ClothingFactory) {
            for (ClothingFactory.ClothingType t : ClothingFactory.ClothingType.values())
                map.put(switchName(t.name()), t.name());
        }
        return map;
    }
    private String switchName(String code) {
        return switch (code) {
            case "PHONE" -> "Smartphone";
            case "LAPTOP" -> "Laptop";
            case "SHIRT" -> "Camisa";
            case "JEANS" -> "Jeans";
            default -> code;
        };
    }
}