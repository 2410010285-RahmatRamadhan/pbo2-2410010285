package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

/** Halaman transaksi peminjaman dan pengembalian buku. */
public class PanelPeminjaman extends JPanel {

    private final BarisLaporanTableModel model = new BarisLaporanTableModel();

    private JLabel peminjamanBaruLabel;
    private JComboBox<Anggota> anggotaCombo;
    private JComboBox<Buku> bukuCombo;
    private JTextField tanggalPinjamField;
    private JButton pinjamButton;
    private JLabel belumKembaliLabel;
    private JTable peminjamanTable;
    private JTextField tanggalKembaliField;
    private JButton kembalikanButton;
    private JLabel statusLabel;

    public PanelPeminjaman() {
        initComponents();
        peminjamanBaruLabel.putClientProperty("FlatLaf.styleClass", "h4");
        belumKembaliLabel.putClientProperty("FlatLaf.styleClass", "h4");
        anggotaCombo.setRenderer(new PenampilPilihan());
        bukuCombo.setRenderer(new PenampilPilihan());
        tanggalPinjamField.putClientProperty("JTextField.placeholderText", "dd/MM/yyyy");
        tanggalKembaliField.putClientProperty("JTextField.placeholderText", "dd/MM/yyyy");
        peminjamanTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(220);
        peminjamanTable.getSelectionModel().addListSelectionListener(
                e -> kembalikanButton.setEnabled(peminjamanTable.getSelectedRow() >= 0));
    }

    private void initComponents() {
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new BorderLayout(0, 16));

        JPanel atasPanel = new JPanel(new BorderLayout(0, 6));
        peminjamanBaruLabel = new JLabel("Peminjaman baru");
        atasPanel.add(peminjamanBaruLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 8);
        gbc.anchor = GridBagConstraints.WEST;

        anggotaCombo = new JComboBox<>(new DefaultComboBoxModel<>());
        bukuCombo = new JComboBox<>(new DefaultComboBoxModel<>());
        tanggalPinjamField = new JTextField(10);
        pinjamButton = new JButton("Pinjam");

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Anggota"), gbc);

        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(anggotaCombo, gbc);

        gbc.gridx = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formPanel.add(new JLabel("Tanggal pinjam"), gbc);

        gbc.gridx = 3;
        formPanel.add(tanggalPinjamField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formPanel.add(new JLabel("Buku"), gbc);

        gbc.gridx = 1; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(bukuCombo, gbc);

        gbc.gridx = 3; gbc.gridwidth = 1; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formPanel.add(pinjamButton, gbc);

        atasPanel.add(formPanel, BorderLayout.CENTER);
        add(atasPanel, BorderLayout.NORTH);

        JPanel tengahPanel = new JPanel(new BorderLayout(0, 6));
        belumKembaliLabel = new JLabel("Buku yang belum dikembalikan");
        tengahPanel.add(belumKembaliLabel, BorderLayout.NORTH);

        peminjamanTable = new JTable(model);
        tengahPanel.add(new JScrollPane(peminjamanTable), BorderLayout.CENTER);

        JPanel bawahPanel = new JPanel(new BorderLayout(0, 8));
        JPanel kembaliPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        tanggalKembaliField = new JTextField(10);
        kembalikanButton = new JButton("Kembalikan");
        kembalikanButton.setEnabled(false);

        kembaliPanel.add(new JLabel("Tanggal kembali"));
        kembaliPanel.add(tanggalKembaliField);
        kembaliPanel.add(kembalikanButton);

        statusLabel = new JLabel(" ");
        bawahPanel.add(kembaliPanel, BorderLayout.NORTH);
        bawahPanel.add(statusLabel, BorderLayout.SOUTH);

        tengahPanel.add(bawahPanel, BorderLayout.SOUTH);
        add(tengahPanel, BorderLayout.CENTER);
    }

    public JButton getPinjamButton() { return pinjamButton; }
    public JButton getKembalikanButton() { return kembalikanButton; }
    public Anggota getAnggotaTerpilih() { return (Anggota) anggotaCombo.getSelectedItem(); }
    public Buku getBukuTerpilih() { return (Buku) bukuCombo.getSelectedItem(); }
    public String getTanggalPinjam() { return tanggalPinjamField.getText(); }
    public String getTanggalKembali() { return tanggalKembaliField.getText(); }

    public void setTanggal(String tanggal) {
        tanggalPinjamField.setText(tanggal);
        tanggalKembaliField.setText(tanggal);
    }

    public void tampilkanPilihan(List<Anggota> anggotaList, List<Buku> bukuList) {
        Anggota anggotaLama = getAnggotaTerpilih();
        Buku bukuLama = getBukuTerpilih();

        DefaultComboBoxModel<Anggota> anggotaModel = new DefaultComboBoxModel<>(anggotaList.toArray(new Anggota[0]));
        anggotaCombo.setModel(anggotaModel);
        if (anggotaLama != null) {
            for (int i = 0; i < anggotaList.size(); i++) {
                if (anggotaList.get(i).id() == anggotaLama.id()) {
                    anggotaCombo.setSelectedIndex(i);
                    break;
                }
            }
        }

        DefaultComboBoxModel<Buku> bukuModel = new DefaultComboBoxModel<>(bukuList.toArray(new Buku[0]));
        bukuCombo.setModel(bukuModel);
        if (bukuLama != null) {
            for (int i = 0; i < bukuList.size(); i++) {
                if (bukuList.get(i).id() == bukuLama.id()) {
                    bukuCombo.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    public void tampilkanPeminjamanAktif(List<BarisLaporan> daftar, LocalDate acuan) {
        model.setData(daftar, acuan);
        kembalikanButton.setEnabled(peminjamanTable.getSelectedRow() >= 0);
    }

    public BarisLaporan getPeminjamanTerpilih() {
        int baris = peminjamanTable.getSelectedRow();
        return baris < 0 ? null : model.get(peminjamanTable.convertRowIndexToModel(baris));
    }

    public void tampilkanInfo(String pesan) { statusLabel.setText(pesan); }
    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Perhatian", JOptionPane.WARNING_MESSAGE);
    }
    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Kesalahan", JOptionPane.ERROR_MESSAGE);
    }
    public boolean konfirmasi(String pertanyaan) {
        return JOptionPane.showConfirmDialog(this, pertanyaan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }
}
