package view.barang;

import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.UIManager;

import model.Barang;
import net.miginfocom.swing.MigLayout;

public class BarangDialog extends JDialog {

    private final JTextField kodeBarangField = new JTextField(15);
    private final JTextField namaBarangField = new JTextField(25);
    private final JTextField kategoriField   = new JTextField(20);
    private final JTextField stokField       = new JTextField(10);
    private final JTextField hargaField      = new JTextField(10);

    private final JButton saveButton   = new JButton("Simpan");
    private final JButton cancelButton = new JButton("Batal");

    private Barang barang;

    public BarangDialog(JFrame owner) {
        super(owner, "Tambah Barang", true);
        this.barang = new Barang();
        setupUI();
    }

    public BarangDialog(JFrame owner, Barang barangToEdit) {
        super(owner, "Edit Barang", true);
        this.barang = barangToEdit;
        setupUI();

        kodeBarangField.setText(barangToEdit.getKodeBarang());
        kodeBarangField.setEnabled(false); // kode unik, tidak boleh diubah
        namaBarangField.setText(barangToEdit.getNamaBarang());
        kategoriField.setText(barangToEdit.getKategori());
        stokField.setText(String.valueOf(barangToEdit.getStok()));
        hargaField.setText(String.valueOf(barangToEdit.getHarga()));
    }

    private void setupUI() {
        setLayout(new MigLayout("fill, insets 30", "[right]20[grow]"));

        add(new JLabel("Kode Barang"));
        add(kodeBarangField, "growx, wrap");

        add(new JLabel("Nama Barang"));
        add(namaBarangField, "growx, wrap");

        add(new JLabel("Kategori"));
        add(kategoriField, "growx, wrap");

        add(new JLabel("Stok"));
        add(stokField, "growx, wrap");

        add(new JLabel("Harga"));
        add(hargaField, "growx, wrap");

        saveButton.setFont(saveButton.getFont().deriveFont(Font.BOLD));
        saveButton.setBackground(UIManager.getColor("Button.default.background"));

        JPanel btnPanel = new JPanel(new MigLayout("", "[]10[]"));
        cancelButton.addActionListener(e -> dispose());

        btnPanel.add(cancelButton);
        btnPanel.add(saveButton);

        add(btnPanel, "span, right");

        pack();
        setMinimumSize(new Dimension(500, 420));
        setLocationRelativeTo(getOwner());
    }

    public JButton getSaveButton() {
        return saveButton;
    }

    public Barang getBarang() {
        barang.setKodeBarang(kodeBarangField.getText().trim());
        barang.setNamaBarang(namaBarangField.getText().trim());
        barang.setKategori(kategoriField.getText().trim());

        barang.setStok(parseInt(stokField.getText()));
        barang.setHarga(parseInt(hargaField.getText()));

        return barang;
    }

    private int parseInt(String val) {
        try {
            return Integer.parseInt(val.trim());
        } catch (Exception e) {
            return 0;
        }
    }
}
