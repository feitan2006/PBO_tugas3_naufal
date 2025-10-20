
package javatugas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class buah {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Masukkan jumlah buah mangga (pcs): ");
        int mangga = Integer.parseInt(br.readLine());

        System.out.print("Masukkan jumlah tetangga: ");
        int tetangga = Integer.parseInt(br.readLine());

        System.out.print("Masukkan jumlah jambu yang diberikan per tetangga (pcs): ");
        int jambuPerTetangga = Integer.parseInt(br.readLine());

        System.out.print("Masukkan jumlah buah mangga busuk (pcs): ");
        int manggaBusuk = Integer.parseInt(br.readLine());

        int totalJambu = tetangga * jambuPerTetangga;
        int totalBuah = (mangga - manggaBusuk) + totalJambu;

        System.out.println("\n===== HASIL =====");
        System.out.println("Total jambu yang dibeli: " + totalJambu + " pcs");
        System.out.println("Total buah mangga yang masih baik: " + (mangga - manggaBusuk) + " pcs");
        System.out.println("Total semua buah yang dibeli: " + totalBuah + " pcs");

    }
}
