/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum_21052026;

/**
 *
 * @author ACER
 */
public class PembayaranEWallet extends Pembayaran implements CetakStruk{
    private String namaEWallet;

    public PembayaranEWallet(String namaEWallet, String idTransaksi, double jumlahBayar) {
        super(idTransaksi, jumlahBayar);
        this.namaEWallet = namaEWallet;
    }

    public String getNamaEWallet() {
        return namaEWallet;
    }

    public void setNamaEWallet(String namaEWallet) {
        this.namaEWallet = namaEWallet;
    }

    @Override
    public void prosesPembayaran() {
        System.out.println("Proses pembayaran dengan EWallet");
        System.out.println("Nama EWallet : "+namaEWallet);
        System.out.println("Id Transaksi :"+idTransaksi);
        System.out.println("Jumlah Bayar : Rp."+jumlahBayar);
    }
    
    
    @Override
    public void cetak(){
        System.out.println("==========Struk EWallet=========");
        System.out.println("ID Transaksi = "+idTransaksi);
        System.out.println("Jumlah Bayar = "+jumlahBayar);
        System.out.println("Nama EWallet = "+namaEWallet);
    }

   
   

    
    
    
}
