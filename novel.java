
package javatugas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class novel {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Masukkan jumlah novel yang akan dicetak: ");
        int jumlahNovel = Integer.parseInt(br.readLine());

        System.out.print("Masukkan tebal novel (lembar per novel): ");
        int tebalNovel = Integer.parseInt(br.readLine());

        // kecepatan mesin = 1 lembar/detik
        int totalLembar = jumlahNovel * tebalNovel;
        int totalDetik = totalLembar; 

        int hari = totalDetik / 86400;
        int sisaHari = totalDetik % 86400;

        int jam = sisaHari / 3600;
        int sisaJam = sisaHari % 3600;

        int menit = sisaJam / 60;
        int detik = sisaJam % 60;

        System.out.println("\n===== HASIL =====");
        System.out.println("Total waktu cetak: ");
        System.out.println(hari + " hari, " + jam + " jam, " + menit + " menit, " + detik + " detik");

    }
}
