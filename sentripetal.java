
package javatugas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class sentripetal {
    public static void main(String[] args)throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("=== Program Menghitung Gaya Sentripetal ===");
        System.out.print("Masukkan massa benda (kg): ");
        double massa = Double.parseDouble(br.readLine());

        System.out.print("Masukkan kecepatan benda (m/s): ");
        double kecepatan = Double.parseDouble(br.readLine());

        System.out.print("Masukkan jari-jari lintasan (m): ");
        double jariJari = Double.parseDouble(br.readLine());

        double gayaSentripetal = (massa * (kecepatan * kecepatan)) / jariJari;

        System.out.println("\n===== HASIL =====");
        System.out.println("Gaya Sentripetal = " + gayaSentripetal + " Newton (N)");

    }
    
}
