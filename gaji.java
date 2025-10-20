
package javatugas;

import java.util.Scanner;


public class gaji {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Nomor Induk Karyawan (NIK): ");
        String nik = input.nextLine();

        System.out.print("Nama Karyawan: ");
        String nama = input.nextLine();

        System.out.print("Alamat: ");
        String alamat = input.nextLine();

        // Data tetap
        String jabatan = "Manajer";
        int gajiPokok = 2000000;
        int tunjanganJabatan = 300000;
        int tunjanganIstri = 200000;
        int tunjanganAnak = 150000;

        // Hitung total gaji, pajak, dan gaji bersih
        int totalGaji = gajiPokok + tunjanganJabatan + tunjanganIstri + tunjanganAnak;
        double pajak = 0.1 * totalGaji;
        double gajiBersih = totalGaji - pajak;

        // Output hasil
        System.out.println("\n===== SLIP GAJI PEGAWAI =====");
        System.out.println("NIK            : " + nik);
        System.out.println("Nama           : " + nama);
        System.out.println("Alamat         : " + alamat);
        System.out.println("Jabatan        : " + jabatan);
        System.out.println("-------------------------------");
        System.out.println("Gaji Pokok         : Rp " + gajiPokok);
        System.out.println("Tunjangan Jabatan  : Rp " + tunjanganJabatan);
        System.out.println("Tunjangan Istri    : Rp " + tunjanganIstri);
        System.out.println("Tunjangan Anak     : Rp " + tunjanganAnak);
        System.out.println("-------------------------------");
        System.out.println("Total Gaji         : Rp " + totalGaji);
        System.out.println("Pajak (10%)        : Rp " + pajak);
        System.out.println("Gaji Bersih        : Rp " + gajiBersih);

        input.close();

    }
}
