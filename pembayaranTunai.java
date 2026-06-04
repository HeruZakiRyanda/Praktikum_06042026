/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum_21052026;

/**
 *
 * @author ACER
 */
public class pembayaranTunai extends Pembayaran implements CetakStruk{
   
    private double jumlahDiBerikan;

    public pembayaranTunai(double jumlahDiBerikan, String idTransaksi, double jumlahBayar) {
        super(idTransaksi, jumlahBayar);
        this.jumlahDiBerikan = jumlahDiBerikan;
    }


    public double getJumlahDiBerikan() {
        return jumlahDiBerikan;
    }

    public void setJumlahDiBerikan(double jumlahDiBerikan) {
        this.jumlahDiBerikan = jumlahDiBerikan;
    }
    
    @Override
    public void prosesPembayaran() {
        System.out.println("Proses Pembayaran Secara Tunai :");
        System.out.println("ID Transaksi : "+idTransaksi);
        System.out.println("Jumlah Bayar : Rp."+jumlahBayar);
        System.out.println("Jumlah DiBerikan : Rp."+jumlahDiBerikan);
        if(jumlahDiBerikan >= jumlahBayar){
            double kembalian = jumlahDiBerikan - jumlahBayar;
            System.out.println("Proses Pembayaran Berhasil");
            System.out.println("Kembalian : Rp."+kembalian);
        }
        else {
            double kekurangan = jumlahBayar - jumlahDiBerikan;
            System.out.println("Proses Pembayaran Gagal");
            System.out.println("Uang yang diberikan kurang : Rp."+kekurangan);
        }
    }

    @Override
    public void cetak() {
        System.out.println("==========Struk Tunai=========");
        System.out.println("ID Transaksi = "+idTransaksi);
        System.out.println("Jumlah Bayar = "+jumlahBayar);
        System.out.println("Uang Bayar = "+jumlahDiBerikan);
    }

  
    
    
    
}
