package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

/** Menampilkan ringkasan Anggota dan Buku pada JComboBox. */
public class PenampilPilihan extends DefaultListCellRenderer {

    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index,
            boolean isSelected, boolean cellHasFocus) {
        String teks = switch (value) {
            case Anggota a -> a.npm() + "  " + a.nama();
            case Buku b -> b.kode() + "  " + b.judul() + " (stok " + b.stok() + ")";
            case null -> "";
            default -> value.toString();
        };
        return super.getListCellRendererComponent(list, teks, index, isSelected, cellHasFocus);
    }
}
