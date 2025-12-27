package view.transaksi;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;
import model.Transaksi;

public class TransaksiTableModel extends AbstractTableModel {

    private final String[] columns = {
        "ID", "Kode Barang", "Jenis", "Jumlah",
        "Stok Sebelum", "Stok Sesudah", "Waktu"
    };

    private List<Transaksi> data = new ArrayList<>();

    public void setData(List<Transaksi> data) {
        this.data = data;
        fireTableDataChanged();
    }

    public Transaksi getTransaksiAt(int row) {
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
        Transaksi t = data.get(rowIndex);

        switch (columnIndex) {
            case 0: return t.getId();
            case 1: return t.getKodeBarang();   
            case 2: return t.getJenis();
            case 3: return t.getJumlah();
            case 4: return t.getStokSebelum();
            case 5: return t.getStokSesudah();
            case 6: return t.getCreatedAt();
            default: return null;
        }
    }

}
