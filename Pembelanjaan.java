
package javatugas;

import java.io.DataInputStream;
import java.io.IOException;


public class Pembelanjaan {
    public static void main(String[] args) throws IOException{
        DataInputStream dis = new DataInputStream(System.in);
        
        System.out.print("Nama: ");
        String nama = dis.readLine();
        
        System.out.print("Total Belanja: ");
        double totalBelanja = Double.parseDouble(dis.readLine());
        
        System.out.print("Diskon (%): ");
        double diskon = Double.parseDouble(dis.readLine());
        
        double total = totalBelanja - (totalBelanja * diskon / 100);
        
        System.out.print("Bayar: ");
        double bayar = Double.parseDouble(dis.readLine());
        
        double kembalian = bayar - total;
        
        System.out.println("\n===== STRUK PEMBELANJAAN =====");
        System.out.println("Nama        : " + nama);
        System.out.println("Total Belanja : Rp " + totalBelanja);
        System.out.println("Diskon       : " + diskon + "%");
        System.out.println("Total Bayar  : Rp " + total);
        System.out.println("Dibayar      : Rp " + bayar);
        System.out.println("Kembalian    : Rp " + kembalian);

    }
}
