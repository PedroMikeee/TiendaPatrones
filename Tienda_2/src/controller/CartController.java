package controller;

import java.util.List;

import model.core.Item;
import service.CartService;
import view.dto.DecorateRequest;

/**
 * Controller del carrito.
 * Recibe peticiones de la View, delega en CartService y expone lecturas para la UI.
 */
public class CartController {

    private final CartService cart;

    public CartController(CartService cart) {
        this.cart = cart;
    }

    // --------- Comandos de construcción del carrito ---------

    /** Agrega un StoreProduct (Leaf) al carrito. */
    public void addStoreProduct(String typeKey, String sku, int qty) {
        cart.addStoreProduct(typeKey, sku, qty);
    }

    /** Inicia un bundle (Composite) temporal para ir agregando ítems. */
    public void addBundle(String name) {
        cart.startBundle(name);
    }

    /** Agrega un ítem (StoreProduct) al bundle abierto. */
    public void addItemToBundle(String typeKey, String sku, int qty) {
        cart.addItemToCurrentBundle(typeKey, sku, qty);
    }

    /** Cierra el bundle abierto aplicando descuento y lo agrega al carrito. */
    public void closeBundleWithDiscount(double pct) {
        cart.closeBundle(pct);
    }

    // --------- Decorators sobre el último ítem agregado ---------

    /** Aplica un decorador según el DTO recibido desde la View. */
    public void decorate(DecorateRequest req) {
        switch (req.type()) {
            case GIFT_WRAP -> cart.applyGiftWrap(req.cost());
            case WARRANTY  -> cart.applyExtendedWarranty(req.percent());
            case EXPRESS   -> cart.applyExpressShipping(req.fee());
            default -> throw new IllegalArgumentException("Tipo de decoración no soportado: " + req.type());
        }
    }

    // --------- Consultas para la View ---------

    /** Imprime el recibo por consola (útil para debug o modo CLI). */
    public void printReceipt() {
        cart.printReceipt();
    }

    /** Total actual del carrito. */
    public double total() {
        return cart.total();
    }

    /** Lista inmutable de ítems del carrito para poblar tablas en la View. */
    public List<Item> getItems() {
        return cart.items();
    }
}
