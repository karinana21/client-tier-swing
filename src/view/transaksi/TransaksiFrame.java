package view.transaksi;

import java.awt.Dimension;
import java.awt.Font;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import api.TransaksiApiClient;
import model.Transaksi;
import net.miginfocom.swing.MigLayout;
import worker.transaksi.LoadTransaksiWorker;

public class TransaksiFrame extends JFrame {

    private final JTextField searchField = new JTextField(30);
    private final JButton masukButton = new JButton("Transaksi Masuk");
    private final JButton keluarButton = new JButton("Transaksi Keluar");
    private final JButton refreshButton = new JButton("Refresh");
    private final JButton closeButton = new JButton("Keluar");
    private final JButton pdfButton = new JButton("Generate PDF");
    private final JLabel totalRecordsLabel = new JLabel("0 Data");

    private final JTable transaksiTable = new JTable();
    private final TransaksiTableModel transaksiTableModel = new TransaksiTableModel();
    private final JProgressBar progressBar = new JProgressBar();
    private final TransaksiApiClient apiClient = new TransaksiApiClient();

    public TransaksiFrame() {
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Riwayat Transaksi Barang");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new MigLayout(
                "fill, insets 20",
                "[grow]",
                "[]10[]10[grow]10[]10[]"
        ));

        transaksiTable.setModel(transaksiTableModel);
        progressBar.setStringPainted(true);

        JLabel titleLabel = new JLabel("Data Transaksi");
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 18f));

        add(titleLabel, "wrap, span 2");
        add(createSearchPanel(), "growx, w 70%");
        add(createButtonPanel(), "wrap, right, w 30%");
        add(new JScrollPane(transaksiTable), "grow, wrap, span 2");
        add(progressBar, "growx, h 20!, wrap, span 2");
        add(totalRecordsLabel, "right, span 2");

        pack();
        setMinimumSize(new Dimension(1000, 600));
        setLocationRelativeTo(null);
    }

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new MigLayout(""));
        panel.add(new JLabel("Cari Transaksi:"));
        panel.add(searchField, "growx");
        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new MigLayout("right"));
        panel.add(masukButton);
        panel.add(keluarButton);
        panel.add(refreshButton);
        panel.add(closeButton);
        panel.add(pdfButton);
        return panel;
    }

    public void reloadTable() {
        progressBar.setIndeterminate(true);
        new LoadTransaksiWorker(this, apiClient).execute();
    }

    public void setTableData(List<Transaksi> data) {
        transaksiTableModel.setData(data);
        totalRecordsLabel.setText(data.size() + " Data");
        progressBar.setIndeterminate(false);
    }

    public void clearForm() {
        searchField.setText("");
    }

    // ===== GETTER (dipakai Controller) =====

    public JTextField getSearchField() {
        return searchField;
    }

    public JButton getMasukButton() {
        return masukButton;
    }

    public JButton getKeluarButton() {
        return keluarButton;
    }

    public JButton getRefreshButton() {
        return refreshButton;
    }

    public JTable getTransaksiTable() {
        return transaksiTable;
    }

    public TransaksiTableModel getTransaksiTableModel() {
        return transaksiTableModel;
    }

    public JProgressBar getProgressBar() {
        return progressBar;
    }

    public JLabel getTotalRecordsLabel() {
        return totalRecordsLabel;
    }

    public JButton getCloseButton() {
        return closeButton;
    }

    public JButton getPdfButton() {
        return pdfButton;
    }
}
