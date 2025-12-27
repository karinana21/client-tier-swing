package controller;

import api.BarangApiClient;
import api.WebSocketClientHandler;
import model.Barang;
import view.barang.BarangDialog;
import view.barang.BarangFrame;
import worker.barang.DeleteBarangWorker;
import worker.barang.LoadBarangWorker;
import worker.barang.SaveBarangWorker;
import worker.barang.UpdateBarangWorker;
import view.transaksi.TransaksiFrame;
import controller.TransaksiController;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

public class BarangController {

    private final BarangFrame frame;
    private final BarangApiClient apiClient = new BarangApiClient();

    private List<Barang> allBarang = new ArrayList<>();
    private List<Barang> displayedBarang = new ArrayList<>();

    private WebSocketClientHandler wsClient;

    public BarangController(BarangFrame frame) {
        this.frame = frame;
        setupEventListeners();
        setupWebSocket();
        loadAllBarang();
    }

    /* ================= REALTIME ================= */

    private void setupWebSocket() {
        try {
            wsClient = new WebSocketClientHandler(
                    new URI("ws://localhost:3000"),
                    msg -> SwingUtilities.invokeLater(this::loadAllBarang)
            );
            wsClient.connect();
        } catch (URISyntaxException e) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Gagal koneksi realtime:\n" + e.getMessage(),
                    "WebSocket Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /* ================= EVENT LISTENER ================= */

    private void setupEventListeners() {

        frame.getAddButton().addActionListener(e -> openDialog(null));
        frame.getRefreshButton().addActionListener(e -> loadAllBarang());
        frame.getDeleteButton().addActionListener(e -> deleteSelected());
        frame.getTransaksiButton().addActionListener(e -> {
        TransaksiFrame tf = new TransaksiFrame();
            new TransaksiController(tf);
            tf.setVisible(true);
        });


        frame.getBarangTable().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int viewRow = frame.getBarangTable().getSelectedRow();
                    if (viewRow >= 0) {
                        int modelRow = frame.getBarangTable()
                                .convertRowIndexToModel(viewRow);
                        openDialog(displayedBarang.get(modelRow));
                    }
                }
            }
        });

        frame.getSearchField().getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { filter(); }
            @Override public void removeUpdate(DocumentEvent e) { filter(); }
            @Override public void changedUpdate(DocumentEvent e) { filter(); }

            private void filter() {
                String key = frame.getSearchField().getText();
                key = (key == null) ? "" : key.toLowerCase();

                displayedBarang.clear();

                for (Barang b : allBarang) {
                    if (b.getKodeBarang().toLowerCase().contains(key)
                            || b.getNamaBarang().toLowerCase().contains(key)
                            || b.getKategori().toLowerCase().contains(key)) {
                        displayedBarang.add(b);
                    }
                }

                frame.getBarangTableModel().setData(displayedBarang);
                updateTotal();
            }
        });
    }

    /* ================= CRUD ================= */

    private void openDialog(Barang barang) {

        BarangDialog dialog = (barang == null)
                ? new BarangDialog(frame)
                : new BarangDialog(frame, barang);

        dialog.getSaveButton().addActionListener(e -> {
            Barang data = dialog.getBarang();

            SwingWorker<Void, Void> worker =
                    (barang == null)
                            ? new SaveBarangWorker(frame, apiClient, data)
                            : new UpdateBarangWorker(frame, apiClient, data);

            worker.addPropertyChangeListener(evt -> {
                if (SwingWorker.StateValue.DONE.equals(evt.getNewValue())) {
                    dialog.dispose();
                    loadAllBarang();
                }
            });

            worker.execute();
        });

        dialog.setVisible(true);
    }

    private void deleteSelected() {
        int viewRow = frame.getBarangTable().getSelectedRow();
        if (viewRow < 0) {
            JOptionPane.showMessageDialog(frame, "Pilih data terlebih dahulu");
            return;
        }

        int modelRow = frame.getBarangTable()
                .convertRowIndexToModel(viewRow);

        Barang barang = displayedBarang.get(modelRow);

        int confirm = JOptionPane.showConfirmDialog(
                frame,
                "Hapus barang:\n" + barang.getNamaBarang() +
                        " (" + barang.getKodeBarang() + ")?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            DeleteBarangWorker worker =
                    new DeleteBarangWorker(frame, apiClient, barang);

            worker.addPropertyChangeListener(evt -> {
                if (SwingWorker.StateValue.DONE.equals(evt.getNewValue())) {
                    loadAllBarang();
                }
            });

            worker.execute();
        }
    }

    private void loadAllBarang() {

        frame.getProgressBar().setIndeterminate(true);
        frame.getProgressBar().setString("Memuat data...");

        LoadBarangWorker worker =
                new LoadBarangWorker(frame, apiClient);

        worker.addPropertyChangeListener(evt -> {
            if (SwingWorker.StateValue.DONE.equals(evt.getNewValue())) {
                try {
                    allBarang = worker.get();
                    displayedBarang = new ArrayList<>(allBarang);

                    frame.getBarangTableModel().setData(displayedBarang);
                    updateTotal();

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(frame, "Gagal memuat data barang");
                } finally {
                    frame.getProgressBar().setIndeterminate(false);
                    frame.getProgressBar().setString("Ready");
                }
            }
        });

        worker.execute();
    }


    private void updateTotal() {
        frame.getTotalRecordsLabel().setText(displayedBarang.size() + " Data");
    }
}
