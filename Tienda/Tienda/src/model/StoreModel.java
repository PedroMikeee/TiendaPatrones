package model;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/** Modelo de aplicación. */
public class StoreModel {
    private final java.util.List<OrderItem> cart = new java.util.ArrayList<>();

    public List<Product.Category> categories() { return FactoryRegistry.getInstance().categories(); }
    public List<Product> catalog(Product.Category category) { return FactoryRegistry.getInstance().factoryOf(category).listProducts(); }
    public Product create(Product.Category category, String typeCode) { return FactoryRegistry.getInstance().factoryOf(category).create(typeCode); }
    public Map<String, String> typeCodesByCategory(Product.Category category) { return FactoryRegistry.getInstance().typeCodesByCategory(category); }

    public void addToCart(Product product, int qty) {
        if (qty <= 0) throw new IllegalArgumentException("Cantidad inválida");
        for (int i = 0; i < cart.size(); i++) {
            OrderItem it = cart.get(i);
            if (it.product().id().equals(product.id())) {
                int newQty = it.quantity() + qty;
                cart.set(i, new OrderItem(it.product(), newQty));
                return;
            }
        }
        cart.add(new OrderItem(product, qty));
    }

    public java.util.List<OrderItem> cartItems() { return java.util.List.copyOf(cart); }
    public void clearCart() { cart.clear(); }
    public BigDecimal cartTotal() { return cart.stream().map(OrderItem::subtotal).reduce(BigDecimal.ZERO, BigDecimal::add); }
}