package Util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * Clase utilitaria para manejo seguro y formateo de valores monetarios.
 *
 * Internamente usa BigDecimal para evitar errores de redondeo.
 *
 * Ejemplo:
 * Money price = Money.of(3200.00);
 * Money total = price.multiply(3).add(Money.of(45.50));
 * System.out.println(total.format());  // "$9,645.50"
 */
public final class Money implements Comparable<Money> {

    private static final int SCALE = 2; // dos decimales estándar
    private static final RoundingMode ROUND = RoundingMode.HALF_UP;
    private static final Locale DEFAULT_LOCALE = new Locale("es", "CO");

    private final BigDecimal value;

    /** Crea una instancia de Money con el valor dado. */
    private Money(BigDecimal value) {
        this.value = value.setScale(SCALE, ROUND);
    }

    /** Crea una instancia desde un double. */
    public static Money of(double amount) {
        return new Money(BigDecimal.valueOf(amount));
    }

    /** Crea una instancia desde un BigDecimal. */
    public static Money of(BigDecimal amount) {
        return new Money(amount);
    }

    /** Devuelve el valor numérico como double. */
    public double toDouble() {
        return value.doubleValue();
    }

    /** Suma otro Money. */
    public Money add(Money other) {
        return new Money(this.value.add(other.value));
    }

    /** Resta otro Money. */
    public Money subtract(Money other) {
        return new Money(this.value.subtract(other.value));
    }

    /** Multiplica por un factor (double). */
    public Money multiply(double factor) {
        return new Money(this.value.multiply(BigDecimal.valueOf(factor)));
    }

    /** Devuelve una versión negativa del valor. */
    public Money negate() {
        return new Money(this.value.negate());
    }

    /** Formatea según la configuración regional (por defecto Colombia). */
    public String format() {
        NumberFormat nf = NumberFormat.getCurrencyInstance(DEFAULT_LOCALE);
        return nf.format(value);
    }

    /** Formatea en una moneda específica (ej. USD, EUR, COP). */
    public String format(Locale locale) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(locale);
        return nf.format(value);
    }

    /** Devuelve el valor interno BigDecimal. */
    public BigDecimal asBigDecimal() {
        return value;
    }

    @Override
    public int compareTo(Money other) {
        return this.value.compareTo(other.value);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Money other)) return false;
        return this.value.compareTo(other.value) == 0;
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

    @Override
    public String toString() {
        return format();
    }
}
