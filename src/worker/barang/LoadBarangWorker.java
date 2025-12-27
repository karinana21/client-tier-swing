package worker.barang;

import javax.swing.SwingWorker;
import javax.swing.JOptionPane;
import java.util.List;

import api.BarangApiClient;
import model.Barang;
import view.barang.BarangFrame;

public class LoadBarangWorker extends SwingWorker<List<Barang>, Void> {

    private final BarangFrame frame;
    private final BarangApiClient apiClient;

    public LoadBarangWorker(BarangFrame frame, BarangApiClient apiClient) {
        this.frame = frame;
        this.apiClient = apiClient;
    }

    @Override
    protected List<Barang> doInBackground() throws Exception {
        frame.getProgressBar().setIndeterminate(true);
        return apiClient.findAll();
    }

    @Override
    protected void done() {
        try {
            List<Barang> data = get();
            frame.getBarangTableModel().setData(data);
            frame.getTotalRecordsLabel().setText(data.size() + " Data");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Gagal load data: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        } finally {
            frame.getProgressBar().setIndeterminate(false);
        }
    }
}


