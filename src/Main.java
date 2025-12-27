import javax.swing.SwingUtilities;

import com.formdev.flatlaf.FlatLightLaf;

import controller.BarangController;
import view.barang.BarangFrame;

public class Main {
    public static void main(String[] args) {
        FlatLightLaf.setup(); 
        SwingUtilities.invokeLater(() -> {

            BarangFrame frame = new BarangFrame();
            new BarangController(frame);

            frame.setVisible(true);
        });
    }
}
