package worker.transaksi;

import javax.swing.SwingWorker;
import javax.swing.JOptionPane;

import api.TransaksiApiClient;
import model.Transaksi;
import view.transaksi.TransaksiFrame;

public class SaveTransaksiWorker extends SwingWorker<Void, Void> {

    private final TransaksiFrame frame;
    private final TransaksiApiClient apiClient;
    private final Transaksi transaksi;

    public SaveTransaksiWorker(
            TransaksiFrame frame,
            TransaksiApiClient apiClient,
            Transaksi transaksi
    ) {
        this.frame = frame;
        this.apiClient = apiClient;
        this.transaksi = transaksi;
    }

    @Override
    protected Void doInBackground() throws Exception {
        apiClient.create(transaksi);
        return null;
    }

    @Override
    protected void done() {
        try {
            get();
            JOptionPane.showMessageDialog(
                    frame,
                    "Transaksi berhasil disimpan",
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE
            );

            frame.reloadTable();
            frame.clearForm();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Gagal menyimpan transaksi: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
