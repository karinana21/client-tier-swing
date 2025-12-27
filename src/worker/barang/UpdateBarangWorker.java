package worker.barang;

import javax.swing.SwingWorker;
import javax.swing.JOptionPane;

import api.BarangApiClient;
import model.Barang;
import view.barang.BarangFrame;

public class UpdateBarangWorker extends SwingWorker<Void, Void> {

    private final BarangFrame frame;
    private final BarangApiClient apiClient;
    private final Barang barang;

    public UpdateBarangWorker(
            BarangFrame frame,
            BarangApiClient apiClient,
            Barang barang
    ) {
        this.frame = frame;
        this.apiClient = apiClient;
        this.barang = barang;
    }

    @Override
    protected Void doInBackground() throws Exception {
        apiClient.update(barang);
        return null;
    }

    @Override
    protected void done() {
        try {
            get();
            JOptionPane.showMessageDialog(
                    frame,
                    "Barang berhasil diperbarui",
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE
            );
            frame.reloadTable();
            frame.clearForm();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Gagal memperbarui barang: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
