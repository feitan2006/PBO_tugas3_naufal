
package javatugas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;


public class perbedaan {
    public static void main(String[] args)throws IOException{
        // Input menggunakan Scanner
        Scanner sc = new Scanner(System.in);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("=== Menggunakan Scanner ===");
        System.out.print("Masukkan nama: ");
        String nama1 = sc.nextLine();

        System.out.print("Masukkan umur: ");
        int umur1 = sc.nextInt();
        sc.nextLine(); // membersihkan buffer enter

        System.out.println("Nama: " + nama1 + ", Umur: " + umur1);

        // Input menggunakan BufferedReader
        System.out.println("\n=== Menggunakan BufferedReader ===");
        System.out.print("Masukkan nama: ");
        String nama2 = br.readLine();

        System.out.print("Masukkan umur: ");
        int umur2 = Integer.parseInt(br.readLine());

        System.out.println("Nama: " + nama2 + ", Umur: " + umur2);

        sc.close();
        br.close();

    }
}
