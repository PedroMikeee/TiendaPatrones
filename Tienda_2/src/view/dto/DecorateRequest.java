package view.dto;

/**
 * DTO para aplicar un decorador a un Item del carrito.
 *
 * Se usa en CartController -> CartService para decidir
 * qué tipo de decorador aplicar y con qué valores.
 */
public record DecorateRequest(
        Type type,      // Tipo de decorador: GIFT_WRAP, WARRANTY o EXPRESS
        double cost,    // Costo fijo (GiftWrap)
        double percent, // Porcentaje adicional (ExtendedWarranty)
        double fee      // Costo fijo (ExpressShipping)
) {
    /** Enumeración de los tipos de decoradores disponibles. */
    public enum Type {
        GIFT_WRAP,      // 🎁 Empaque de regalo
        WARRANTY,       // 🛠️ Garantía extendida
        EXPRESS         // 📦 Envío exprés
    }
}
