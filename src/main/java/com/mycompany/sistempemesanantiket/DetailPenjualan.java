package com.mycompany.sistempemesanantiket;
public class DetailPenjualan {
    private Tiket tiket;
    private int jumlah;
    public DetailPenjualan(Tiket t, int q) { this.tiket = t; this.jumlah = q; }
    public double getTotalBayar() { return tiket.getHarga() * jumlah; }
}