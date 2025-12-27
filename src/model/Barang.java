package model;

import com.google.gson.annotations.SerializedName;

public class Barang {

    @SerializedName("id")
    private int id;

    @SerializedName("kode_barang")
    private String kodeBarang;

    @SerializedName("nama_barang")
    private String namaBarang;

    @SerializedName("kategori")
    private String kategori;

    @SerializedName("stok")
    private int stok;

    @SerializedName("harga")
    private int harga;

    // ===== GETTER =====
    public int getId() { return id; }
    public String getKodeBarang() { return kodeBarang; }
    public String getNamaBarang() { return namaBarang; }
    public String getKategori() { return kategori; }
    public int getStok() { return stok; }
    public int getHarga() { return harga; }

    // ===== SETTER (dipakai dialog) =====
    public void setKodeBarang(String kodeBarang) {
        this.kodeBarang = kodeBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }
}
