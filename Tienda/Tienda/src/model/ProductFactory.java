package model;

import java.util.List;

/** Abstract Factory: familia de productos. */
public interface ProductFactory {
    Product.Category category();
    List<Product> listProducts();
    Product create(String typeCode); // devuelve clon (EditableProduct)
}