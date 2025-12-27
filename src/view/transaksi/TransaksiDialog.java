package view.transaksi;

import model.Transaksi;

import javax.swing.*;
import net.miginfocom.swing.MigLayout;
import java.awt.*;

public class TransaksiDialog extends JDialog {

    private JTextField kodeBarangField = new JTextField(20);
    private JTextField jumlahField = new JTextField(10);

    private JButton simpanButton = new JButton("Simpan");
    private JButton batalButton = new JButton("Batal");

    private String jenis;
    private Transaksi transaksi;

    public TransaksiDialog(JFrame owner, String jenis) {
        super(owner, "Transaksi Barang " + jenis, true);
        this.jenis = jenis;
        this.transaksi = new Transaksi();
        setupUI();
    }

    private void setupUI() {
        setLayout(new MigLayout("fill, insets 20", "[right]20[grow]"));

        add(new JLabel("Kode Barang"));
        add(kodeBarangField, "growx, wrap");

        add(new JLabel("Jumlah " + jenis));
        add(jumlahField, "growx, wrap");

        JPanel btnPanel = new JPanel(new MigLayout("", "[]10[]"));
        btnPanel.add(batalButton);
        btnPanel.add(simpanButton);

        add(btnPanel, "span, right");

        batalButton.addActionListener(e -> dispose());

        setSize(400, 220);
        setLocationRelativeTo(getOwner());
    }

    public JButton getSimpanButton() {
        return simpanButton;
    }

    public Transaksi getTransaksi() {
        transaksi.setKodeBarang(kodeBarangField.getText().trim());
        transaksi.setJenis(jenis);
        transaksi.setJumlah(Integer.parseInt(jumlahField.getText().trim()));
        return transaksi;
    }
}
