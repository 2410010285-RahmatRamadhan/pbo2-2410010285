package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.print.PrinterException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.TableModel;

/** Halaman laporan daftar peminjaman dan rekap per buku. */
public class PanelLaporan extends JPanel {

    private final BarisLaporanTableModel peminjamanModel = new BarisLaporanTableModel();
    private final RekapBukuTableModel rekapModel = new RekapBukuTableModel();

    private JTextField dariField;
    private JTextField sampaiField;
    private JComboBox<StatusPeminjaman> statusCombo;
    private JButton tampilkanButton;
    private JTabbedPane laporanTab;
    private JTable peminjamanTable;
    private JTable rekapTable;
    private JLabel ringkasanLabel;
    private JButton eksporButton;
    private JButton cetakButton;

    public PanelLaporan() {
        initComponents();
        dariField.putClientProperty("JTextField.placeholderText", "dd/MM/yyyy");
        sampaiField.putClientProperty("JTextField.placeholderText", "dd/MM/yyyy");
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(200);
        rekapTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        rekapTable.getColumnModel().getColumn(1).setPreferredWidth(280);
    }

    private void initComponents() {
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new BorderLayout(0, 8));

        JPanel penyaringPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        dariField = new JTextField(10);
        sampaiField = new JTextField(10);
        statusCombo = new JComboBox<>(new DefaultComboBoxModel<>(StatusPeminjaman.values()));
        tampilkanButton = new JButton("Tampilkan");

        penyaringPanel.add(new JLabel("Tanggal pinjam dari"));
        penyaringPanel.add(dariField);
        penyaringPanel.add(new JLabel("sampai"));
        penyaringPanel.add(sampaiField);
        penyaringPanel.add(new JLabel("Status"));
        penyaringPanel.add(statusCombo);
        penyaringPanel.add(tampilkanButton);
        add(penyaringPanel, BorderLayout.NORTH);

        laporanTab = new JTabbedPane();
        peminjamanTable = new JTable(peminjamanModel);
        rekapTable = new JTable(rekapModel);
        laporanTab.addTab("Daftar Peminjaman", new JScrollPane(peminjamanTable));
        laporanTab.addTab("Rekap per Buku", new JScrollPane(rekapTable));
        add(laporanTab, BorderLayout.CENTER);

        JPanel bawahPanel = new JPanel(new BorderLayout(8, 0));
        ringkasanLabel = new JLabel(" ");
        bawahPanel.add(ringkasanLabel, BorderLayout.WEST);

        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        eksporButton = new JButton("Ekspor CSV");
        cetakButton = new JButton("Cetak");
        tombolPanel.add(eksporButton);
        tombolPanel.add(cetakButton);
        bawahPanel.add(tombolPanel, BorderLayout.EAST);

        add(bawahPanel, BorderLayout.SOUTH);
    }

    public JButton getTampilkanButton() { return tampilkanButton; }
    public JButton getEksporButton() { return eksporButton; }
    public JButton getCetakButton() { return cetakButton; }
    public String getDari() { return dariField.getText(); }
    public String getSampai() { return sampaiField.getText(); }
    public StatusPeminjaman getStatus() { return (StatusPeminjaman) statusCombo.getSelectedItem(); }

    public void setRentang(String dari, String sampai) {
        dariField.setText(dari);
        sampaiField.setText(sampai);
    }

    public void tampilkanLaporan(List<BarisLaporan> daftar, List<RekapBuku> rekap, LocalDate acuan) {
        peminjamanModel.setData(daftar, acuan);
        rekapModel.setData(rekap);
    }

    public void tampilkanRingkasan(String teks) {
        ringkasanLabel.setText(teks);
    }

    public String getJudulLaporanAktif() {
        int idx = laporanTab.getSelectedIndex();
        return idx < 0 ? "Laporan" : laporanTab.getTitleAt(idx);
    }

    public TableModel getModelAktif() {
        return laporanTab.getSelectedIndex() == 1 ? rekapModel : peminjamanModel;
    }

    public Path pilihFileCsv(String namaAwal) {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new java.io.File(namaAwal));
        chooser.setFileFilter(new FileNameExtensionFilter("CSV Files (*.csv)", "csv"));
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            Path p = chooser.getSelectedFile().toPath();
            if (!p.toString().toLowerCase().endsWith(".csv")) {
                p = Path.of(p.toString() + ".csv");
            }
            return p;
        }
        return null;
    }

    public boolean cetakTabelAktif(String judul) throws PrinterException {
        JTable tabelAktif = laporanTab.getSelectedIndex() == 1 ? rekapTable : peminjamanTable;
        return tabelAktif.print(JTable.PrintMode.FIT_WIDTH,
                new java.text.MessageFormat(judul),
                new java.text.MessageFormat("Halaman {0}"));
    }

    public void tampilkanInfo(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }
    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Perhatian", JOptionPane.WARNING_MESSAGE);
    }
    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Kesalahan", JOptionPane.ERROR_MESSAGE);
    }
}
