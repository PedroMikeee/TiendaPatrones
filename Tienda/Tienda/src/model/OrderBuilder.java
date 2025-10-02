package model;

public interface OrderBuilder {
    OrderBuilder customer(String name);
    OrderBuilder address(String address);
    OrderBuilder paymentMethod(String method);
    OrderBuilder addItem(Product product, int quantity);
    Order build();
    void reset();
}