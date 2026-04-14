package com.mycompany.sistempemesanantiket;
import java.util.ArrayList;
import java.util.List;

public class Penjualan {
    private Customer customer; 
    private List<DetailPenjualan> listDetail = new ArrayList<>();

    public Penjualan(Customer customer) { this.customer = customer; }
    public void tambahItem(Tiket t, int q) { listDetail.add(new DetailPenjualan(t, q)); }
    public Customer getCustomer() { return customer; }
    public double getGrandTotal() {
        double total = 0;
        for (DetailPenjualan dp : listDetail) { total += dp.getTotalBayar(); }
        return total;
    }
}