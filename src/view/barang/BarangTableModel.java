package view.barang;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;
import model.Barang;

public class BarangTableModel extends AbstractTableModel {

    private final String[] columns = {
        "ID", "Kode Barang", "Nama Barang", "Kategori", "Stok", "Harga"
    };

    private List<Barang> data = new ArrayList<>();

    public void setData(List<Barang> data) {
        this.data = data;
        fireTableDataChanged();
    }

    public Barang getBarangAt(int row) {
        return data.get(row);
    }

    @Override
    public int getRowCount() {
        return data == null ? 0 : data.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Barang b = data.get(rowIndex);
        switch (columnIndex) {
            case 0: return b.getId();
            case 1: return b.getKodeBarang();
            case 2: return b.getNamaBarang();
            case 3: return b.getKategori();
            case 4: return b.getStok();
            case 5: return b.getHarga();
            default: return null;
        }
    }
}
