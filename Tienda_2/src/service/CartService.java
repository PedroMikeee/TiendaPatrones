package service;

import java.util.List;
import java.util.Map;

import model.core.Item;
import model.product.StoreProduct;
import model.composite.Bundle;
import model.decorator.ExtendedWarranty;
import model.decorator.ExpressShipping;
import model.decorator.GiftWrap;
import model.flyweight.ProductType;
import repository.CatalogRepository;
import repository.CartRepository;

/**
 * Servicio de carrito: orquesta reglas de negocio para construir el carrito,
 * crear bundles (Composite), aplicar decoradores y calcular totales.
 */
public class CartService {

    private final CatalogRepository catalogRepo;
    private final CartRepository cartRepo;

    // Bundle en construcción (opcional)
    private Bundle currentBundle = null;

    public CartService(CatalogRepository catalogRepo, CartRepository cartRepo) {
        this.catalogRepo = catalogRepo;
        this.cartRepo = cartRepo;
    }

    // ----------------- Operaciones con productos -----------------

    /** Agrega un StoreProduct (Leaf) al carrito, usando un ProductType del catálogo. */
    public void addStoreProduct(String typeKey, String sku, int qty) {
        if (!catalogRepo.exists(typeKey)) {
            throw new IllegalArgumentException("El tipo de producto no existe: " + typeKey);
        }
        ProductType type = catalogRepo.get(typeKey);
        Item p = new StoreProduct(sku, Math.max(1, qty), Map.of(), type);
        cartRepo.add(p);
    }

    // ----------------- Ciclo de vida de un Bundle (Composite) -----------------

    /** Inicia un bundle temporal para agregar ítems. */
    public void startBundle(String name) {
        if (currentBundle != null) {
            throw new IllegalStateException("Ya hay un bundle en construcción. Ciérralo antes de iniciar otro.");
        }
        currentBundle = new Bundle(name);
    }

    /** Agrega un producto (Leaf) al bundle en construcción. */
    public void addItemToCurrentBundle(String typeKey, String sku, int qty) {
        ensureBundleOpen();
        if (!catalogRepo.exists(typeKey)) {
            throw new IllegalArgumentException("El tipo de producto no existe: " + typeKey);
        }
        ProductType type = catalogRepo.get(typeKey);
        currentBundle.add(new StoreProduct(sku, Math.max(1, qty), Map.of(), type));
    }

    /** Cierra el bundle aplicando descuento y lo agrega al carrito. */
    public void closeBundle(double discountPct) {
        ensureBundleOpen();
        currentBundle.discount(discountPct);
        cartRepo.add(currentBundle);
        currentBundle = null;
    }

    private void ensureBundleOpen() {
        if (currentBundle == null) {
            throw new IllegalStateException("No hay bundle en construcción. Llama a startBundle(nombre) primero.");
        }
    }

    // ----------------- Decorators sobre el último ítem agregado -----------------

    /** Agrega empaque de regalo (costo fijo) al último ítem del carrito. */
    public void applyGiftWrap(double cost) {
        cartRepo.decorateLast(i -> new GiftWrap(i, cost));
    }

    /** Agrega garantía extendida (porcentaje) al último ítem del carrito. */
    public void applyExtendedWarranty(double pct) {
        cartRepo.decorateLast(i -> new ExtendedWarranty(i, pct));
    }

    /** Agrega envío exprés (costo fijo) al último ítem del carrito. */
    public void applyExpressShipping(double fee) {
        cartRepo.decorateLast(i -> new ExpressShipping(i, fee));
    }

    // ----------------- Consultas -----------------

    /** Imprime recibo por consola (útil en modo CLI / debug). */
    public void printReceipt() {
        cartRepo.printReceipt();
    }

    /** Total actual del carrito. */
    public double total() {
        return cartRepo.total();
    }

    /** Vista inmutable de ítems para la UI. */
    public List<Item> items() {
        return cartRepo.items();
    }

    /** Limpia el carrito (útil para pruebas o reinicio). */
    public void clear() {
        cartRepo.clear();
        currentBundle = null;
    }
}
