package com.mycompany.sistempemesanantiket;
public class Tiket {
    private String namaKonser;
    private KategoriTiket kategori;
    public Tiket(String nk, KategoriTiket kt) { this.namaKonser = nk; this.kategori = kt; }
    public double getHarga() { return kategori.getHarga(); }
}