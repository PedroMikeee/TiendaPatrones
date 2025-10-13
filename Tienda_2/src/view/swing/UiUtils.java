package view.swing;

import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * Utilidades de UI para vistas Swing.
 * - Diálogos informativos, error, warning
 * - Confirmaciones y prompts
 * - Helpers de Look&Feel, centrado, y ejecución segura en EDT
 * - Formateo simple de moneda (por defecto es-CO)
 */
public final class UiUtils {

    private static final Locale DEFAULT_LOCALE = new Locale("es", "CO");

    private UiUtils() {}

    /* ==================== Diálogos ==================== */

    public static void info(Component parent, String msg) {
        JOptionPane.showMessageDialog(parent, msg, "Información",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void warn(Component parent, String msg) {
        JOptionPane.showMessageDialog(parent, msg, "Advertencia",
                JOptionPane.WARNING_MESSAGE);
    }

    public static void error(Component parent, String msg) {
        JOptionPane.showMessageDialog(parent, msg, "Error",
                JOptionPane.ERROR_MESSAGE);
    }

    /** Retorna true si el usuario acepta (Sí). */
    public static boolean confirm(Component parent, String question) {
        int res = JOptionPane.showConfirmDialog(parent, question, "Confirmar",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return res == JOptionPane.YES_OPTION;
    }

    /** Prompt de texto (retorna null si se cancela). */
    public static String prompt(Component parent, String title, String message, String defaultValue) {
        return (String) JOptionPane.showInputDialog(
                parent, message, title, JOptionPane.QUESTION_MESSAGE, null, null, defaultValue);
    }

    /* ==================== Look & Feel / Ventanas ==================== */

    /** Intenta aplicar el Look & Feel nativo del SO. */
    public static void setSystemLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            // Ajustes de fuentes suaves (opcional)
            setDefaultFonts(new Font("Segoe UI", Font.PLAIN, 14));
        } catch (Exception ignored) {}
    }

    /** Centra un Window en pantalla. */
    public static void centerOnScreen(Window w) {
        w.setLocationRelativeTo(null);
    }

    /** Intenta setear un ícono en la ventana (silencioso si falla). */
    public static void setWindowIcon(Window w, Image icon) {
        try {
            if (w instanceof Frame f) f.setIconImage(icon);
        } catch (Exception ignored) {}
    }

    /** Cambia algunas fuentes por defecto (opcional). */
    public static void setDefaultFonts(Font font) {
        UIManager.put("Label.font", font);
        UIManager.put("Button.font", font);
        UIManager.put("TextField.font", font);
        UIManager.put("FormattedTextField.font", font);
        UIManager.put("TextArea.font", font);
        UIManager.put("Table.font", font.deriveFont(13f));
        UIManager.put("ComboBox.font", font);
        UIManager.put("TabbedPane.font", font);
        UIManager.put("List.font", font);
        UIManager.put("Menu.font", font);
        UIManager.put("MenuItem.font", font);
        UIManager.put("CheckBox.font", font);
        UIManager.put("RadioButton.font", font);
    }

    /* ==================== Ejecución en EDT ==================== */

    /** Ejecuta runnable en el EDT; si ya estás en EDT, corre de inmediato. */
    public static void runOnEdt(Runnable r) {
        if (SwingUtilities.isEventDispatchThread()) {
            r.run();
        } else {
            SwingUtilities.invokeLater(r);
        }
    }

    /**
     * Ejecuta una acción y maneja cualquier excepción mostrando un diálogo de error.
     */
    public static void runSafely(Component parent, Runnable r) {
        try {
            r.run();
        } catch (Exception ex) {
            error(parent, ex.getMessage() != null ? ex.getMessage() : ex.toString());
        }
    }

    /* ==================== Formateo ==================== */

    /** Formatea un número como moneda usando es-CO por defecto. */
    public static String formatCurrency(double amount) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(DEFAULT_LOCALE);
        return nf.format(amount);
    }

    /** Formatea como moneda con Locale custom. */
    public static String formatCurrency(double amount, Locale locale) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(locale);
        return nf.format(amount);
    }
}
