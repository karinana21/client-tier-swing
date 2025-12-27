package model;

import com.google.gson.annotations.SerializedName;

public class Transaksi {

    private int id;

    @SerializedName("kode_barang")
    private String kodeBarang;

    private String jenis;
    private int jumlah;

    @SerializedName("stok_sebelum")
    private int stokSebelum;

    @SerializedName("stok_sesudah")
    private int stokSesudah;

    @SerializedName("created_at")
    private String createdAt;

    // ===== GETTER =====
    public int getId() {
        return id;
    }

    public String getKodeBarang() {
        return kodeBarang;
    }

    public String getJenis() {
        return jenis;
    }

    public int getJumlah() {
        return jumlah;
    }

    public int getStokSebelum() {
        return stokSebelum;
    }

    public int getStokSesudah() {
        return stokSesudah;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    // ===== SETTER (untuk CREATE) =====
    public void setKodeBarang(String kodeBarang) {
        this.kodeBarang = kodeBarang;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }
}
