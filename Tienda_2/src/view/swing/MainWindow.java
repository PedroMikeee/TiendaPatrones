package view.swing;

import javax.swing.*;
import java.awt.*;

import controller.CatalogController;
import controller.CartController;

public class MainWindow extends JFrame {

    public MainWindow(CatalogController catalogCtl, CartController cartCtl) {
        super("Tienda — MVC + Composite/Decorator/Flyweight (Swing)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 640);
        setLocationRelativeTo(null);

        // Contenido
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Catálogo", new CatalogPanel(catalogCtl, cartCtl));
        tabs.addTab("Carrito",  new CartPanel(cartCtl));

        setContentPane(tabs);

        // (Opcional) Fuente un poco más grande
        UIManager.put("Label.font", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("Button.font", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("TextField.font", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("Table.font", new Font("Segoe UI", Font.PLAIN, 13));
    }
}
