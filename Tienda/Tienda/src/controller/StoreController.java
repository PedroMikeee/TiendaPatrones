package controller;

import model.*;
import view.JOptionPaneUtil;
import view.MainView;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Controlador: orquesta eventos, aplica descuento al clon editable. */
public class StoreController {
    private final StoreModel model;
    private final MainView view;

    public StoreController(StoreModel model, MainView view) {
        this.model = model;
        this.view = view;
    }

    public void start() {
        view.setCategories(model.categories());
        view.onCategoryChanged(this::handleCategoryChange);
        view.onAddClicked(this::handleAddToCart);
        view.onCheckoutClicked(this::handleCheckout);
        if (!model.categories().isEmpty()) {
            view.setVisible(true);
            handleCategoryChange();
            refreshCart();
        }
    }

    private void handleCategoryChange() {
        var cat = view.selectedCategory();
        if (cat == null) return;
        var map = model.typeCodesByCategory(cat);
        view.setProductTypes(map);
    }

    private void handleAddToCart() {
        var cat = view.selectedCategory();
        var typeCode = view.selectedTypeCode();
        int qty = view.selectedQuantity();
        int discount = view.getDiscountPercent();
        if (cat == null || typeCode == null) return;

        try {
            Product p = model.create(cat, typeCode); // clon editable
            if (discount > 0 && p instanceof EditableProduct ep) {
                BigDecimal newPrice = applyDiscount(p.price(), discount);
                ep.setPrice(newPrice);
                ep.setName(p.name() + " (-" + discount + "%)"); // opcional: reflejar en nombre
            }
            model.addToCart(p, qty);
            refreshCart();
        } catch (Exception ex) {
            JOptionPaneUtil.error(view, "No se pudo agregar: " + ex.getMessage());
        }
    }

    /** Descuento con precisión financiera (2 decimales, HALF_UP). */
    private BigDecimal applyDiscount(BigDecimal base, int percent) {
        if (percent < 0 || percent > 100) throw new IllegalArgumentException("Descuento inválido");
        BigDecimal factor = BigDecimal.valueOf(100 - percent).divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
        return base.multiply(factor).setScale(2, RoundingMode.HALF_UP);
    }

    private void handleCheckout() {
        if (model.cartItems().isEmpty()) {
            JOptionPaneUtil.info(view, "El carrito está vacío");
            return;
        }
        var data = view.promptCheckout();
        if (data == null) return;
        if (!data.isValid()) {
            JOptionPaneUtil.error(view, "Completa todos los datos");
            return;
        }
        SimpleOrderBuilder builder = new SimpleOrderBuilder(); //builder concreto
        builder.customer(data.name).address(data.address).paymentMethod(data.payment); //director
        for (var it : model.cartItems()) builder.addItem(it.product(), it.quantity());
        try {
            Order order = builder.build();//producto final
            view.showOrderSummary(order);
            model.clearCart();
            refreshCart();
            builder.reset();
        } catch (Exception ex) {
            JOptionPaneUtil.error(view, "Error creando pedido: " + ex.getMessage());
        }
    }

    private void refreshCart() {
        view.updateCart(model.cartItems(), model.cartTotal());
    }
}