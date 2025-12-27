package view.transaksi;

import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.UIManager;

import model.Transaksi;
import net.miginfocom.swing.MigLayout;

public class TransaksiKeluarDialog extends JDialog {

    private final JTextField kodeBarangField = new JTextField(15);
    private final JTextField jumlahField     = new JTextField(10);

    private final JButton saveButton   = new JButton("Simpan");
    private final JButton cancelButton = new JButton("Batal");

    private final Transaksi transaksi = new Transaksi();

    public TransaksiKeluarDialog(JFrame owner) {
        super(owner, "Transaksi Barang Keluar", true);
        setupUI();
    }

    private void setupUI() {
        setLayout(new MigLayout("fill, insets 30", "[right]20[grow]"));

        add(new JLabel("Kode Barang"));
        add(kodeBarangField, "growx, wrap");

        add(new JLabel("Jumlah Keluar"));
        add(jumlahField, "growx, wrap");

        saveButton.setFont(saveButton.getFont().deriveFont(Font.BOLD));
        saveButton.setBackground(UIManager.getColor("Button.default.background"));

        JPanel btnPanel = new JPanel(new MigLayout("", "[]10[]"));
        cancelButton.addActionListener(e -> dispose());

        btnPanel.add(cancelButton);
        btnPanel.add(saveButton);

        add(btnPanel, "span, right");

        pack();
        setMinimumSize(new Dimension(420, 260));
        setLocationRelativeTo(getOwner());
    }

    public JButton getSaveButton() {
        return saveButton;
    }

    public Transaksi getTransaksi() {
        transaksi.setKodeBarang(kodeBarangField.getText().trim());
        transaksi.setJenis("KELUAR");
        transaksi.setJumlah(parseInt(jumlahField.getText()));
        return transaksi;
    }

    private int parseInt(String val) {
        try {
            return Integer.parseInt(val.trim());
        } catch (Exception e) {
            return 0;
        }
    }
}
