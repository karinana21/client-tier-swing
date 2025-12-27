package worker.barang;

import javax.swing.SwingWorker;
import javax.swing.JOptionPane;

import api.BarangApiClient;
import model.Barang;
import view.barang.BarangFrame;

public class DeleteBarangWorker extends SwingWorker<Void, Void> {

    private final BarangFrame frame;
    private final BarangApiClient apiClient;
    private final int idBarang;

    public DeleteBarangWorker(
            BarangFrame frame,
            BarangApiClient apiClient,
            Barang barang
    ) {
        this.frame = frame;
        this.apiClient = apiClient;
        this.idBarang = barang.getId(); 
    }

    @Override
    protected Void doInBackground() throws Exception {
        apiClient.delete(idBarang); 
        return null;
    }

    @Override
    protected void done() {
        try {
            get();
            JOptionPane.showMessageDialog(
                    frame,
                    "Barang berhasil dihapus",
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE
            );

            frame.reloadTable(); // refresh data

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Gagal menghapus barang: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
