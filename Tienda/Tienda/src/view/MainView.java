package view;

import model.Order;
import model.OrderItem;
import model.Product;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/** Vista Swing: ahora con control de Descuento (%). */
public class MainView extends JFrame {
    private final JComboBox<Product.Category> cbCategory = new JComboBox<>();
    private final JComboBox<String> cbProductType = new JComboBox<>();
    private final JSpinner spQuantity = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
    private final JSpinner spDiscount = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1)); // %
    private final JButton btnAdd = new JButton("Agregar al carrito");
    private final JTable tblCart = new JTable();
    private final JLabel lblTotal = new JLabel("$0.00");
    private final JButton btnCheckout = new JButton("Checkout");
    private final CartTableModel cartModel = new CartTableModel();

    public MainView() {
        super("Tienda MVC • AF + Builder + Singleton + Prototype + Descuento");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(880, 560);
        setLocationRelativeTo(null);

        tblCart.setModel(cartModel);
        tblCart.setFillsViewportHeight(true);

        JPanel top = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6); c.gridy=0;
        c.gridx=0; top.add(new JLabel("Categoría:"), c);
        c.gridx=1; top.add(cbCategory, c);
        c.gridx=2; top.add(new JLabel("Producto:"), c);
        c.gridx=3; top.add(cbProductType, c);
        c.gridx=4; top.add(new JLabel("Cantidad:"), c);
        c.gridx=5; top.add(spQuantity, c);
        c.gridx=6; top.add(new JLabel("Descuento %:"), c);
        c.gridx=7; top.add(spDiscount, c);
        c.gridx=8; top.add(btnAdd, c);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(new JLabel("Total: "));
        bottom.add(lblTotal);
        bottom.add(btnCheckout);

        setLayout(new BorderLayout());
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(tblCart), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    public void setCategories(List<Product.Category> categories) { cbCategory.removeAllItems(); for (var cat : categories) cbCategory.addItem(cat); }
    public void setProductTypes(Map<String, String> displayToCode) {
        cbProductType.removeAllItems();
        for (String name : displayToCode.keySet()) cbProductType.addItem(name);
        cbProductType.putClientProperty("codes", displayToCode);
    }

    public Product.Category selectedCategory() { return (Product.Category) cbCategory.getSelectedItem(); }
    public String selectedTypeCode() {
        @SuppressWarnings("unchecked") Map<String,String> map = (Map<String, String>) cbProductType.getClientProperty("codes");
        String display = (String) cbProductType.getSelectedItem();
        return (map != null && display != null) ? map.get(display) : null;
    }
    public int selectedQuantity() { return (Integer) spQuantity.getValue(); }
    public int getDiscountPercent() { return (Integer) spDiscount.getValue(); }

    public void onCategoryChanged(Runnable r) { cbCategory.addActionListener(e -> r.run()); }
    public void onAddClicked(Runnable r) { btnAdd.addActionListener(e -> r.run()); }
    public void onCheckoutClicked(Runnable r) { btnCheckout.addActionListener(e -> r.run()); }

    public void updateCart(java.util.List<OrderItem> items, BigDecimal total) {
        cartModel.setItems(items);
        lblTotal.setText("$" + total);
    }

    public CheckoutData promptCheckout() {
        JTextField name = new JTextField();
        JTextField address = new JTextField();
        JComboBox<String> pay = new JComboBox<>(new String[]{"Tarjeta", "Transferencia", "Efectivo"});
        JPanel panel = new JPanel(new GridLayout(0,1,6,6));
        panel.add(new JLabel("Nombre:")); panel.add(name);
        panel.add(new JLabel("Dirección:")); panel.add(address);
        panel.add(new JLabel("Método de pago:")); panel.add(pay);
        int ok = JOptionPane.showConfirmDialog(this, panel, "Datos de Checkout", JOptionPane.OK_CANCEL_OPTION);
        if (ok == JOptionPane.OK_OPTION) return new CheckoutData(name.getText().trim(), address.getText().trim(), (String) pay.getSelectedItem());
        return null;
    }

    public void showOrderSummary(Order order) {
        JTextArea area = new JTextArea(order.toString());
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JOptionPane.showMessageDialog(this, new JScrollPane(area), "Pedido creado", JOptionPane.INFORMATION_MESSAGE);
    }

    public static final class CheckoutData {
        public final String name, address, payment;
        public CheckoutData(String n, String a, String p) { this.name=n; this.address=a; this.payment=p; }
        public boolean isValid() { return !name.isBlank() && !address.isBlank() && !payment.isBlank(); }
    }

    static final class CartTableModel extends AbstractTableModel {
        private java.util.List<OrderItem> items = java.util.List.of();
        private final String[] cols = {"Producto", "Precio", "Cantidad", "Subtotal"};
        public void setItems(java.util.List<OrderItem> items) { this.items = items; fireTableDataChanged(); }
        @Override public int getRowCount() { return items.size(); }
        @Override public int getColumnCount() { return cols.length; }
        @Override public String getColumnName(int c) { return cols[c]; }
        @Override public Object getValueAt(int rowIndex, int columnIndex) {
            OrderItem it = items.get(rowIndex);
            return switch (columnIndex) {
                case 0 -> it.product().name();
                case 1 -> "$" + it.product().price();
                case 2 -> it.quantity();
                case 3 -> "$" + it.subtotal();
                default -> "";
            };
        }
        @Override public boolean isCellEditable(int r, int c) { return false; }
    }
}