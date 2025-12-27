package worker.transaksi;

import javax.swing.SwingWorker;
import javax.swing.JOptionPane;
import java.util.List;

import api.TransaksiApiClient;
import model.Transaksi;
import view.transaksi.TransaksiFrame;

public class LoadTransaksiWorker extends SwingWorker<List<Transaksi>, Void> {

    private final TransaksiFrame frame;
    private final TransaksiApiClient apiClient;

    public LoadTransaksiWorker(
            TransaksiFrame frame,
            TransaksiApiClient apiClient
    ) {
        this.frame = frame;
        this.apiClient = apiClient;
    }

    @Override
    protected List<Transaksi> doInBackground() throws Exception {
        return apiClient.findAll();
    }

    @Override
    protected void done() {
        try {
            List<Transaksi> data = get();
            frame.setTableData(data);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Gagal memuat data transaksi: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
