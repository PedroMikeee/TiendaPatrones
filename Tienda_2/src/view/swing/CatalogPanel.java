package view.swing;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

import controller.CatalogController;
import controller.CartController;
import view.dto.AddProductRequest;
import view.dto.DecorateRequest;

public class CatalogPanel extends JPanel {

    private final CatalogController catalogCtl;
    private final CartController cartCtl;

    // Sección “Agregar al carrito”
    private JComboBox<String> cbTypeKey;
    private JTextField tfSku;
    private JSpinner spQty;

    // Sección “Nuevo ProductType”
    private JTextField nfKey, nfBrand, nfModel, nfImage, nfBasePrice;
    private JTextArea  nfSpecs;

    // Tabla Catálogo
    private final CatalogTableModel catalogTableModel = new CatalogTableModel();

    public CatalogPanel(CatalogController catalogCtl, CartController cartCtl) {
        this.catalogCtl = catalogCtl;
        this.cartCtl = cartCtl;
        buildUi();
        refreshCatalogViews(); // carga combo y tabla
    }

    private void buildUi() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        // ====== Panel A: Agregar StoreProduct al carrito ======
        JPanel pAddToCart = new JPanel(new GridBagLayout());
        pAddToCart.setBorder(BorderFactory.createTitledBorder("Agregar producto al carrito (desde ProductType existente)"));

        cbTypeKey = new JComboBox<>();
        tfSku     = new JTextField("SKU-001");
        spQty     = new JSpinner(new SpinnerNumberModel(1, 1, 999, 1));

        int r=0;
        addRow(pAddToCart, "Type Key:", cbTypeKey, r++);
        addRow(pAddToCart, "SKU:", tfSku, r++);
        addRow(pAddToCart, "Cantidad:", spQty, r++);

        JButton btnAdd = new JButton("Agregar al carrito");
        btnAdd.addActionListener(e -> UiUtils.runSafely(this, () -> {
            String key = (String) cbTypeKey.getSelectedItem();
            if (key == null || key.isBlank()) throw new IllegalStateException("No hay Type Key seleccionado.");
            cartCtl.addStoreProduct(key, tfSku.getText().trim(), (Integer) spQty.getValue());
            UiUtils.info(this, "Producto agregado al carrito.");
        }));

        JButton btnQuickCombo = new JButton("Combo demo + decoradores");
        btnQuickCombo.setToolTipText("Crea Work&Play (laptop + 2 monitores), 15% desc., regalo y envío exprés.");
        btnQuickCombo.addActionListener(e -> UiUtils.runSafely(this, () -> {
            cartCtl.addBundle("Work&Play");
            cartCtl.addItemToBundle("LAPTOP-ULTRA-16-512","SKU-001",1);
            cartCtl.addItemToBundle("MON-27-240HZ","SKU-002",2);
            cartCtl.closeBundleWithDiscount(0.15);
            cartCtl.decorate(new DecorateRequest(DecorateRequest.Type.GIFT_WRAP, 20.0, 0.0, 0.0));
            cartCtl.decorate(new DecorateRequest(DecorateRequest.Type.EXPRESS, 0.0, 0.0, 45.0));
            UiUtils.info(this, "Combo creado y decorado. Revisa la pestaña Carrito.");
        }));

        GridBagConstraints g2 = new GridBagConstraints();
        g2.gridx = 0; g2.gridy = r; g2.gridwidth = 1; g2.weightx = 0.5; g2.fill = GridBagConstraints.HORIZONTAL; g2.insets = new Insets(8,6,6,6);
        pAddToCart.add(btnAdd, g2);
        g2.gridx = 1; g2.gridy = r; g2.weightx = 0.5;
        pAddToCart.add(btnQuickCombo, g2);

        // ====== Panel B: Crear nuevo ProductType ======
        JPanel pNewType = new JPanel(new GridBagLayout());
        pNewType.setBorder(BorderFactory.createTitledBorder("Registrar nuevo ProductType (Flyweight)"));

        nfKey       = new JTextField("PHONE-128-BLACK");
        nfBrand     = new JTextField("Acme");
        nfModel     = new JTextField("SmartOne 6");
        nfImage     = new JTextField("img-501");
        nfBasePrice = new JTextField("999.99");
        nfSpecs     = new JTextArea(4, 20);
        nfSpecs.setText("RAM=8GB\nAlmacenamiento=128GB\nColor=Black");

        int rr=0;
        addRow(pNewType, "Key:", nfKey, rr++);
        addRow(pNewType, "Brand:", nfBrand, rr++);
        addRow(pNewType, "Model:", nfModel, rr++);
        addRow(pNewType, "ImageId:", nfImage, rr++);
        addRow(pNewType, "Base Price:", nfBasePrice, rr++);
        addRow(pNewType, "Specs (clave=valor por línea):", new JScrollPane(nfSpecs), rr++);

        JButton btnAddType = new JButton("Registrar ProductType");
        btnAddType.addActionListener(e -> UiUtils.runSafely(this, this::onAddProductType));
        GridBagConstraints g3 = new GridBagConstraints();
        g3.gridx = 0; g3.gridy = rr; g3.gridwidth = 2; g3.fill = GridBagConstraints.HORIZONTAL; g3.insets = new Insets(8,6,6,6);
        pNewType.add(btnAddType, g3);

        // ====== Panel C: Tabla del catálogo + botón actualizar ======
        JPanel pCatalogTable = new JPanel(new BorderLayout());
        pCatalogTable.setBorder(BorderFactory.createTitledBorder("Catálogo (ProductTypes registrados)"));
        JTable table = new JTable(catalogTableModel);
        table.setFillsViewportHeight(true);

        JButton btnReload = new JButton("Actualizar catálogo");
        btnReload.addActionListener(e -> refreshCatalogViews());

        pCatalogTable.add(new JScrollPane(table), BorderLayout.CENTER);
        pCatalogTable.add(btnReload, BorderLayout.SOUTH);

        // ====== Layout principal (dos columnas arriba + tabla abajo) ======
        JPanel top = new JPanel(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6,6,6,6);
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.weightx = 1;

        gc.gridx = 0; gc.gridy = 0; gc.weightx = 0.5;
        top.add(pAddToCart, gc);
        gc.gridx = 1; gc.gridy = 0; gc.weightx = 0.5;
        top.add(pNewType, gc);

        add(top, BorderLayout.NORTH);
        add(pCatalogTable, BorderLayout.CENTER);
    }

    private void refreshCatalogViews() {
        // Combo con keys
        var keys = catalogCtl.listTypeKeys().stream().sorted().toList();
        cbTypeKey.removeAllItems();
        for (String k : keys) cbTypeKey.addItem(k);

        // Tabla con detalles
        catalogTableModel.reloadFrom(catalogCtl);
    }

    private void onAddProductType() {
        String key   = nfKey.getText().trim();
        String brand = nfBrand.getText().trim();
        String model = nfModel.getText().trim();
        String image = nfImage.getText().trim();
        double base  = Double.parseDouble(nfBasePrice.getText().trim());
        Map<String,String> specs = parseSpecs(nfSpecs.getText());

        AddProductRequest req = new AddProductRequest(key, brand, model, image, specs, base);
        catalogCtl.addProductType(req);

        UiUtils.info(this, "ProductType registrado: " + key);
        refreshCatalogViews(); // <- refresca combo y tabla para que aparezca el nuevo
    }

    private static Map<String,String> parseSpecs(String text) {
        Map<String,String> map = new HashMap<>();
        if (text == null || text.isBlank()) return map;
        String[] lines = text.split("\\R+");
        for (String ln : lines) {
            String line = ln.trim();
            if (line.isEmpty()) continue;
            int idx = line.indexOf('=');
            if (idx <= 0 || idx >= line.length()-1) continue;
            String k = line.substring(0, idx).trim();
            String v = line.substring(idx+1).trim();
            if (!k.isEmpty()) map.put(k, v);
        }
        return map;
    }

    private static void addRow(JPanel panel, String label, Component field, int row) {
        GridBagConstraints l = new GridBagConstraints();
        l.gridx = 0; l.gridy = row; l.weightx = 0; l.insets = new Insets(4,6,4,6);
        l.anchor = GridBagConstraints.LINE_END;
        panel.add(new JLabel(label), l);

        GridBagConstraints f = new GridBagConstraints();
        f.gridx = 1; f.gridy = row; f.weightx = 1; f.fill = GridBagConstraints.HORIZONTAL;
        f.insets = new Insets(4,6,4,6);
        panel.add(field, f);
    }
}
