package view.swing;

import javax.swing.*;
import java.awt.*;

import controller.CartController;
import view.dto.DecorateRequest;

public class CartPanel extends JPanel {

    private final CartController cartCtl;
    private final CartTableModel tableModel = new CartTableModel();
    private final JLabel lblTotal = new JLabel("TOTAL: $0.00");

    public CartPanel(CartController cartCtl) {
        this.cartCtl = cartCtl;
        buildUi();
        refresh();
    }

    private void buildUi() {
        setLayout(new BorderLayout(8, 8));

        // Tabla
        JTable table = new JTable(tableModel);
        table.setFillsViewportHeight(true);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Botones de decoradores
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnGift     = new JButton("🎁 Empaque regalo +$20");
        JButton btnWarranty = new JButton("🛠 Garantía +8%");
        JButton btnExpress  = new JButton("📦 Envío exprés +$45");
        JButton btnRefresh  = new JButton("Actualizar");
        JButton btnTicket   = new JButton("Imprimir ticket (consola)");

        btnGift.setToolTipText("Decora el ÚLTIMO ítem agregado con empaque de regalo.");
        btnWarranty.setToolTipText("Decora el ÚLTIMO ítem agregado con garantía extendida.");
        btnExpress.setToolTipText("Decora el ÚLTIMO ítem agregado con envío exprés.");

        btnGift.addActionListener(e -> {
            try {
                cartCtl.decorate(new DecorateRequest(
                        DecorateRequest.Type.GIFT_WRAP, 20.0, 0.0, 0.0));
                refresh();
            } catch (Exception ex) {
                UiUtils.error(this, ex.getMessage());
            }
        });

        btnWarranty.addActionListener(e -> {
            try {
                cartCtl.decorate(new DecorateRequest(
                        DecorateRequest.Type.WARRANTY, 0.0, 0.08, 0.0));
                refresh();
            } catch (Exception ex) {
                UiUtils.error(this, ex.getMessage());
            }
        });

        btnExpress.addActionListener(e -> {
            try {
                cartCtl.decorate(new DecorateRequest(
                        DecorateRequest.Type.EXPRESS, 0.0, 0.0, 45.0));
                refresh();
            } catch (Exception ex) {
                UiUtils.error(this, ex.getMessage());
            }
        });

        btnRefresh.addActionListener(e -> refresh());

        btnTicket.addActionListener(e -> {
            cartCtl.printReceipt(); // útil para depurar/CLI
            UiUtils.info(this, "Ticket impreso en la consola.");
        });

        actions.add(btnGift);
        actions.add(btnWarranty);
        actions.add(btnExpress);
        actions.add(btnRefresh);
        actions.add(btnTicket);

        JPanel south = new JPanel(new BorderLayout());
        south.add(actions, BorderLayout.WEST);
        south.add(lblTotal, BorderLayout.EAST);

        add(south, BorderLayout.SOUTH);
    }

    private void refresh() {
        tableModel.reloadFrom(cartCtl);
        lblTotal.setText(String.format("TOTAL: $%.2f", cartCtl.total()));
    }
}
