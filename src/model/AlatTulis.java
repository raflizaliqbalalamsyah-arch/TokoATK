package model;

public class AlatTulis {

    private String kode;
    private String nama;
    private String kategori;
    private int stok;
    private double harga;

    // Constructor kosong
    public AlatTulis() {}

    // Constructor lengkap
    public AlatTulis(String kode, String nama, String kategori, int stok, double harga) {
        this.kode     = kode;
        this.nama     = nama;
        this.kategori = kategori;
        this.stok     = stok;
        this.harga    = harga;
    }

    // ── GETTER ──────────────────────────────
    public String getKode()     { return kode; }
    public String getNama()     { return nama; }
    public String getKategori() { return kategori; }
    public int    getStok()     { return stok; }
    public double getHarga()    { return harga; }

    // ── SETTER ──────────────────────────────
    public void setKode(String kode)         { this.kode = kode; }
    public void setNama(String nama)         { this.nama = nama; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    public void setStok(int stok)            { this.stok = stok; }
    public void setHarga(double harga)       { this.harga = harga; }
}