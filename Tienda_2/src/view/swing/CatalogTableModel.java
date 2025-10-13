package view.swing;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import controller.CatalogController;
import model.flyweight.ProductType;

public class CatalogTableModel extends AbstractTableModel {
    private final String[] cols = {"Key", "Marca", "Modelo", "Precio Base"};
    private final List<Row> data = new ArrayList<>();

    public void reloadFrom(CatalogController ctl) {
        data.clear();
        Set<String> keys = ctl.listTypeKeys();
        for (String k : keys) {
            try {
                ProductType pt = ctl.getType(k);
                data.add(new Row(k, pt.brand(), pt.model(), pt.basePrice()));
            } catch (Exception ignored) {
                // Si la key no está en factory por alguna razón, la saltamos
            }
        }
        fireTableDataChanged();
    }

    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return cols.length; }
    @Override public String getColumnName(int c) { return cols[c]; }
    @Override public Object getValueAt(int r, int c) {
        Row row = data.get(r);
        return switch (c) {
            case 0 -> row.key;
            case 1 -> row.brand;
            case 2 -> row.model;
            case 3 -> String.format("$%.2f", row.basePrice);
            default -> "";
        };
    }

    public String getKeyAt(int rowIndex) { return data.get(rowIndex).key; }

    private static class Row {
        final String key, brand, model;
        final double basePrice;
        Row(String key, String brand, String model, double basePrice) {
            this.key = key; this.brand = brand; this.model = model; this.basePrice = basePrice;
        }
    }
}
