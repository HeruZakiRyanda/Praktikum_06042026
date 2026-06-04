/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum_21052026;

/**
 *
 * @author ACER
 */
public class PembayaranKartuKredit extends Pembayaran implements CetakStruk{
    private String noKartu;
    private String namaKartu;

    public PembayaranKartuKredit(String noKartu, String namaKartu, String idTransaksi, double jumlahBayar) {
        super(idTransaksi, jumlahBayar);
        this.noKartu = noKartu;
        this.namaKartu = namaKartu;
    }

    public String getNoKartu() {
        return noKartu;
    }

    public void setNoKartu(String noKartu) {
        this.noKartu = noKartu;
    }

    public String getNamaKartu() {
        return namaKartu;
    }

    public void setNamaKartu(String namaKartu) {
        this.namaKartu = namaKartu;
    }

    @Override
    public void prosesPembayaran() {
       System.out.println("Proses Pembayaran Dengan Kartu Kredit :");
       System.out.println("Nama Kartu :"+namaKartu);
       System.out.println("No Kartu :"+noKartu);
       System.out.println("ID Transaksi :"+idTransaksi);
       System.out.println("Jumlah Bayar : Rp."+jumlahBayar);
       
    }

   
    public void cetak() {
       System.out.println("==========Struk EWallet=========");
        System.out.println("ID Transaksi = "+idTransaksi);
        System.out.println("Jumlah Bayar = "+jumlahBayar);
        System.out.println("Nama EWallet = "+namaKartu);
        System.out.println("No Kartu"+noKartu);
    }
    
    
}
