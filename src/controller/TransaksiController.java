package controller;

import api.TransaksiApiClient;
import api.WebSocketClientHandler;
import model.Transaksi;
import view.transaksi.TransaksiDialog;
import view.transaksi.TransaksiFrame;
import view.transaksi.TransaksiKeluarDialog;
import view.transaksi.TransaksiMasukDialog;
import worker.transaksi.LoadTransaksiWorker;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

public class TransaksiController {

    private final TransaksiFrame frame;
    private final TransaksiApiClient apiClient = new TransaksiApiClient();

    private List<Transaksi> allTransaksi = new ArrayList<>();
    private List<Transaksi> displayedTransaksi = new ArrayList<>();

    private WebSocketClientHandler wsClient;

    public TransaksiController(TransaksiFrame frame) {
        this.frame = frame;
        setupWebSocket();
        setupSearch();
        setupButtons(); 
        loadAllTransaksi();
    }

    /* ================= REALTIME ================= */

    private void setupWebSocket() {
        wsClient = new WebSocketClientHandler(
                URI.create("ws://localhost:3000"),
                msg -> SwingUtilities.invokeLater(this::loadAllTransaksi)
        );
        wsClient.connect();
    }

    /* ================= SEARCH ================= */

    private void setupSearch() {
        frame.getSearchField().getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { filter(); }
            @Override public void removeUpdate(DocumentEvent e) { filter(); }
            @Override public void changedUpdate(DocumentEvent e) { filter(); }

            private void filter() {
                String key = frame.getSearchField().getText().toLowerCase();
                displayedTransaksi.clear();

                for (Transaksi t : allTransaksi) {
                    if (t.getKodeBarang().toLowerCase().contains(key)
                            || t.getJenis().toLowerCase().contains(key)) {
                        displayedTransaksi.add(t);
                    }
                }

                frame.getTransaksiTableModel().setData(displayedTransaksi);
                updateTotal();
            }
        });
    }

    /* ================= LOAD ================= */

    private void loadAllTransaksi() {

        frame.getProgressBar().setIndeterminate(true);

        LoadTransaksiWorker worker =
                new LoadTransaksiWorker(frame, apiClient);

        worker.addPropertyChangeListener(evt -> {
            if (SwingWorker.StateValue.DONE.equals(evt.getNewValue())) {
                try {
                    allTransaksi = worker.get();
                    displayedTransaksi = new ArrayList<>(allTransaksi);

                    frame.getTransaksiTableModel().setData(displayedTransaksi);
                    updateTotal();

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(frame, "Gagal memuat transaksi");
                } finally {
                    frame.getProgressBar().setIndeterminate(false);
                }
            }
        });

        worker.execute();
    }

    private void setupButtons() {

        frame.getMasukButton().addActionListener(e -> openTransaksiDialog("MASUK"));

        frame.getKeluarButton().addActionListener(e -> openTransaksiDialog("KELUAR"));

        frame.getRefreshButton().addActionListener(e -> loadAllTransaksi());

        frame.getCloseButton().addActionListener(e -> frame.dispose());

        frame.getPdfButton().addActionListener(e -> generatePdf());
    }

    private void generatePdf() {
        try {
            JFileChooser chooser = new JFileChooser();
            chooser.setSelectedFile(
                    new File("laporan_transaksi.pdf")
            );

            if (chooser.showSaveDialog(frame)
                    != JFileChooser.APPROVE_OPTION) {
                return;
            }

            File file = chooser.getSelectedFile();

            util.PdfReportGenerator.generateTransaksiReport(
                    displayedTransaksi,
                    file
            );

            JOptionPane.showMessageDialog(
                    frame,
                    "PDF berhasil dibuat:\n" + file.getAbsolutePath()
            );

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Gagal generate PDF:\n" + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void openTransaksiDialog(String jenis) {

    TransaksiDialog dialog =
            new TransaksiDialog(frame, jenis);

    dialog.getSimpanButton().addActionListener(e -> {
        try {
            Transaksi t = dialog.getTransaksi();
            apiClient.create(t);

            dialog.dispose();
            loadAllTransaksi();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    frame,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    });

    dialog.setVisible(true);
}



    private void updateTotal() {
        frame.getTotalRecordsLabel().setText(displayedTransaksi.size() + " Data");
    }
}
