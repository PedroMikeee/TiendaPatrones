package view.swing;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

import controller.CartController;
import model.core.Item;

/**
 * TableModel sencillo para mostrar el nombre y precio de los ítems del carrito.
 * Se alimenta del CartController (read-only).
 */
public class CartTableModel extends AbstractTableModel {

    private final String[] cols = { "Ítem", "Precio" };
    private final List<Row> data = new ArrayList<>();

    public void reloadFrom(CartController cartCtl) {
        data.clear();
        for (Item it : cartCtl.getItems()) {
            data.add(new Row(it.getName(), it.getPrice()));
        }
        fireTableDataChanged();
    }

    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return cols.length; }
    @Override public String getColumnName(int c) { return cols[c]; }

    @Override
    public Object getValueAt(int r, int c) {
        Row row = data.get(r);
        return (c == 0) ? row.name : String.format("$%.2f", row.price);
    }

    private static class Row {
        final String name;
        final double price;
        Row(String name, double price) {
            this.name = name;
            this.price = price;
        }
    }
}
