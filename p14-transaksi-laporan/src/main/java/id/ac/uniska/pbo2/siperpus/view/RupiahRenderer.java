package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.util.Format;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

/** Merender nilai angka Long sebagai format Rupiah rata kanan pada JTable. */
public class RupiahRenderer extends DefaultTableCellRenderer {

    public RupiahRenderer() {
        setHorizontalAlignment(SwingConstants.RIGHT);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {
        long nilai = value instanceof Number n ? n.longValue() : 0L;
        return super.getTableCellRendererComponent(table, Format.rupiah(nilai),
                isSelected, hasFocus, row, column);
    }
}
