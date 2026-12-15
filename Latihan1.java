package Pemrograman_10;

import java.util.Scanner;
import java.util.Arrays;

public class Latihan1 {
    public static void main(String[] args) {
    // Soal no 1
        Scanner in = new Scanner(System.in);
        int[] nilai = new int[5];
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Nilai ke-" + (i + 1) + " : ");
            nilai[i] = in.nextInt();
        }
        int jumlah = 0;
        for (int i = 0; i < nilai.length; i++) {
            jumlah += nilai[i];
        }
        double rata = (double) jumlah / nilai.length;
        System.out.println("Jumlah " + jumlah + ", rata-rata " + rata);
        System.out.println("  ");


    // Soal no 2
        int[] a = {7, 12, 5, 8, 20, 3, 14};
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) { System.out.println("a[" + i + "] = " + a[i] + " (genap)"); }
        }
        System.out.println("  ");
    
    
    // Soal no 3
        int[] b = new int[6];
        for (int i = 0; i < b.length; i++) { System.out.print("Angka " + (i + 1) + ": "); b[i] = in.nextInt(); }
        int iMaks = 0, iMin = 0;
        for (int i = 1; i < b.length; i++) {
            if (b[i] > b[iMaks]) { iMaks = i; }
            if (b[i] < b[iMin]) { iMin = i; }
        }
        System.out.println("Maks " + b[iMaks] + " (indeks " + iMaks + "), min " + b[iMin] + " (indeks " + iMin + ")");
        System.out.println("  ");


    // Soal no 4
        int[] c = {10, 20, 30, 40, 50, 60};
        System.out.print("Cari: ");
        int t = in.nextInt(), pos = -1;
        for (int i = 0; i < c.length && pos == -1; i++) { if (c[i] == t) { pos = i; } }
        System.out.println(pos == -1 ? t + " tidak ditemukan" : t + " ada di indeks " + pos);
    }
}
