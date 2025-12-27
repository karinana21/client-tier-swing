package view.barang;

import java.awt.Dimension;
import java.util.List;
import javax.swing.*;

import api.BarangApiClient;
import model.Barang;
import net.miginfocom.swing.MigLayout;
import worker.barang.LoadBarangWorker;

public class BarangFrame extends JFrame {

    private final JTextField searchField = new JTextField(25);

    private final JButton addButton = new JButton("Tambah Barang");
    private final JButton refreshButton = new JButton("Refresh");
    private final JButton deleteButton = new JButton("Hapus");
    private final JButton transaksiButton = new JButton("Lihat Transaksi");

    private final JLabel totalRecordsLabel = new JLabel("0 Data");
    private final JLabel statusLabel = new JLabel("Ready");

    private final JTable barangTable = new JTable();
    private final BarangTableModel barangTableModel = new BarangTableModel();
    private final JProgressBar progressBar = new JProgressBar();

    private final BarangApiClient apiClient = new BarangApiClient();

    public BarangFrame() {
        initUI();
    }

    private void initUI() {
        setTitle("Manajemen Data Barang");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new MigLayout(
                "fill, insets 20",
                "[grow]",
                "[]12[]10[]10[grow]10[]"
        ));

        /* ================= JUDUL ================= */
        JLabel titleLabel = new JLabel("Manajemen Data Barang");
        titleLabel.putClientProperty("FlatLaf.style", "font: bold +6");
        add(titleLabel, "wrap");

        /* ================= SEARCH BAR ================= */
        JPanel searchPanel = new JPanel(new MigLayout("fillx", "[][grow][]"));
        searchPanel.add(new JLabel("Cari Barang"));
        searchPanel.add(searchField, "growx");
        searchPanel.add(totalRecordsLabel);
        add(searchPanel, "growx, wrap");

        /* ================= BUTTON BAR ================= */
        JPanel buttonPanel = new JPanel(new MigLayout("right"));
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(addButton);
        buttonPanel.add(transaksiButton);
        add(buttonPanel, "growx, wrap");

        /* ================= TABLE ================= */
        barangTable.setModel(barangTableModel);
        barangTable.setRowHeight(30);
        barangTable.setAutoCreateRowSorter(true);
        barangTable.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(barangTable);
        add(scrollPane, "grow, wrap");

        /* ================= STATUS BAR ================= */
        JPanel statusBar = new JPanel(new MigLayout("fillx", "[grow][]"));

        progressBar.setIndeterminate(false);
        progressBar.setVisible(true);

        statusBar.add(statusLabel, "left");
        statusBar.add(progressBar, "right");

        add(statusBar, "growx");

        setMinimumSize(new Dimension(1100, 650));
        setLocationRelativeTo(null);
    }

    /* ================= DATA ================= */

    public void reloadTable() {
        progressBar.setIndeterminate(true);
        statusLabel.setText("Memuat data...");
        new LoadBarangWorker(this, apiClient).execute();
    }

    public void setTableData(List<Barang> data) {
        barangTableModel.setData(data);
        totalRecordsLabel.setText(data.size() + " Data");
        progressBar.setIndeterminate(false);
        statusLabel.setText("Ready");
    }

    /* ================= GETTER ================= */

    public JTextField getSearchField() {
        return searchField;
    }

    public JButton getAddButton() {
        return addButton;
    }

    public JButton getRefreshButton() {
        return refreshButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public JButton getTransaksiButton() {
        return transaksiButton;
    }

    public JTable getBarangTable() {
        return barangTable;
    }

    public BarangTableModel getBarangTableModel() {
        return barangTableModel;
    }

    public JProgressBar getProgressBar() {
        return progressBar;
    }

    public JLabel getTotalRecordsLabel() {
        return totalRecordsLabel;
    }

    public void clearForm() {
        searchField.setText("");
    }
}
