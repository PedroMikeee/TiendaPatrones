package service;

import java.util.List;

import model.core.Item;

/**
 * Servicio de precios: centraliza el cálculo de totales, descuentos,
 * impuestos u otras reglas de negocio relacionadas con el precio.
 *
 * Se puede ampliar fácilmente para manejar IVA, cupones, membresías,
 * costos logísticos o estrategias dinámicas de precios.
 */
public class PricingService {

    // Por defecto, el IVA o impuesto aplicado (ej. 19% en Colombia)
    private double taxRate = 0.19;

    // Descuento global (aplicable al total del carrito)
    private double globalDiscount = 0.0;

    /** Define el porcentaje de impuesto a aplicar (0.19 = 19%). */
    public void setTaxRate(double taxRate) {
        if (taxRate < 0) throw new IllegalArgumentException("El impuesto no puede ser negativo.");
        this.taxRate = taxRate;
    }

    /** Define un descuento global sobre el subtotal (0.10 = 10%). */
    public void setGlobalDiscount(double discount) {
        if (discount < 0 || discount > 1) throw new IllegalArgumentException("Descuento inválido.");
        this.globalDiscount = discount;
    }

    /** Calcula el subtotal (sin impuestos ni descuentos). */
    public double subtotal(List<Item> items) {
        return items.stream().mapToDouble(Item::getPrice).sum();
    }

    /** Calcula el descuento global sobre el subtotal. */
    public double discountAmount(List<Item> items) {
        return subtotal(items) * globalDiscount;
    }

    /** Calcula el impuesto (IVA) sobre el subtotal menos el descuento. */
    public double taxAmount(List<Item> items) {
        double base = subtotal(items) - discountAmount(items);
        return base * taxRate;
    }

    /** Calcula el total final (subtotal - descuento + impuesto). */
    public double total(List<Item> items) {
        double sub = subtotal(items);
        double disc = discountAmount(items);
        double tax = taxAmount(items);
        return sub - disc + tax;
    }

    /** Devuelve un resumen detallado de precios (útil para ticket o vista). */
    public String summary(List<Item> items) {
        double sub = subtotal(items);
        double disc = discountAmount(items);
        double tax = taxAmount(items);
        double total = total(items);

        return String.format("""
                --- Resumen de precios ---
                Subtotal: $%.2f
                Descuento (%.0f%%): -$%.2f
                IVA (%.0f%%): +$%.2f
                TOTAL: $%.2f
                --------------------------
                """, sub, globalDiscount * 100, disc, taxRate * 100, tax, total);
    }

    /** Reinicia los parámetros de descuento e impuestos. */
    public void reset() {
        this.taxRate = 0.19;
        this.globalDiscount = 0.0;
    }
}
