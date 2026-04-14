package com.mycompany.sistempemesanantiket;
public class KategoriTiket {
    private String namaKategori;
    private double harga;
    public KategoriTiket(String nk, double h) { this.namaKategori = nk; this.harga = h; }
    public double getHarga() { return harga; }
}