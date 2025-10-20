
package javatugas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class waktu {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Masukkan waktu pertama (dalam detik): ");
        int waktu1 = Integer.parseInt(br.readLine());

        System.out.print("Masukkan waktu kedua (dalam detik): ");
        int waktu2 = Integer.parseInt(br.readLine());

        int selisih = Math.abs(waktu1 - waktu2);

        System.out.println("\n===== HASIL =====");
        System.out.println("Selisih waktu: " + selisih + " detik");

    }
}
