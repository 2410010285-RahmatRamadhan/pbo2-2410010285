package id.ac.uniska.pbo2.siperpus.view;

import java.awt.BorderLayout;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.KeyStroke;

/** Jendela utama aplikasi SiPerpus dengan navigasi bertab. */
public class JendelaUtama extends JFrame {

    private final List<Runnable> aksiSaatDibuka = new ArrayList<>();
    private JTabbedPane halamanTab;

    public JendelaUtama(String judul) {
        initComponents();
        setTitle(judul);
        setSize(1100, 640);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic('F');
        JMenuItem keluarItem = new JMenuItem("Keluar");
        keluarItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        keluarItem.addActionListener(this::keluarItemActionPerformed);
        fileMenu.add(keluarItem);

        JMenu bantuanMenu = new JMenu("Bantuan");
        bantuanMenu.setMnemonic('B');
        JMenuItem tentangItem = new JMenuItem("Tentang");
        tentangItem.addActionListener(this::tentangItemActionPerformed);
        bantuanMenu.add(tentangItem);

        menuBar.add(fileMenu);
        menuBar.add(bantuanMenu);
        setJMenuBar(menuBar);

        halamanTab = new JTabbedPane();
        halamanTab.addChangeListener(this::halamanTabStateChanged);
        add(halamanTab, BorderLayout.CENTER);
    }

    private void halamanTabStateChanged(javax.swing.event.ChangeEvent evt) {
        int indeks = halamanTab.getSelectedIndex();
        if (indeks >= 0 && indeks < aksiSaatDibuka.size()) {
            aksiSaatDibuka.get(indeks).run();
        }
    }

    private void keluarItemActionPerformed(java.awt.event.ActionEvent evt) {
        dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING));
    }

    private void tentangItemActionPerformed(java.awt.event.ActionEvent evt) {
        JOptionPane.showMessageDialog(this,
                "SiPerpus\nContoh proyek Pemrograman Berbasis Objek 2\nUNISKA Banjarmasin",
                "Tentang", JOptionPane.INFORMATION_MESSAGE);
    }

    public void tambahHalaman(String judul, JPanel panel, Runnable saatDibuka) {
        aksiSaatDibuka.add(saatDibuka);
        halamanTab.addTab(judul, panel);
    }
}
