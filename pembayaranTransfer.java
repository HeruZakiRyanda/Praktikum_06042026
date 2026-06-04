/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum_21052026;

/**
 *
 * @author ACER
 */
public class pembayaranTransfer extends Pembayaran implements CetakStruk{
    private String namaBank;

    public pembayaranTransfer(String namaBank, String idTransaksi, double jumlahBayar) {
        super(idTransaksi, jumlahBayar);
        this.namaBank = namaBank;
    }

    public String getNamaBank() {
        return namaBank;
    }

    public void setNamaBank(String namaBank) {
        this.namaBank = namaBank;
    }

    @Override
    public void prosesPembayaran() {
        System.out.println("Proses Pembayaran Secara Transfer : ");
        System.out.println("Bank :"+namaBank);
        System.out.println("Id Transaksi : "+idTransaksi);
        System.out.println("Jumlah Pembayaran : Rp."+jumlahBayar);
    }

    @Override
    public void cetak() {
        System.out.println("==========Struk Transfer=========");
        System.out.println("ID Transaksi = "+idTransaksi);
        System.out.println("Jumlah Bayar = "+jumlahBayar);
        System.out.println("Uang Bayar = "+namaBank);
    }
    
    
    
    
}
