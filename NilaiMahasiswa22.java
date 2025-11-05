import java.util.Scanner;

public class NilaiMahasiswa22 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jmlMhs = scn.nextInt();

        int[] arrNilai = new int[jmlMhs];
        int total = 0;
        int tertinggi = Integer.MIN_VALUE;
        int terendah = Integer.MAX_VALUE;

        System.out.println("===============================");
        // Input nilai mahasiswa
        for (int i = 0; i < arrNilai.length; i++) {
            System.out.print("Masukkan nilai Mahasiswa ke-" + (i + 1) + ": ");
            arrNilai[i] = scn.nextInt();

            // Hitung total
            total += arrNilai[i];

            // Cek nilai tertinggi dan terendah
            if (arrNilai[i] > tertinggi) {
                tertinggi = arrNilai[i];
            }
            if (arrNilai[i] < terendah) {
                terendah = arrNilai[i];
            }
        }

        double rataRata = (double) total / jmlMhs;

        System.out.println("===============================");
        System.out.println("Daftar nilai mahasiswa:");
        for (int i = 0; i < arrNilai.length; i++) {
            System.out.println("Mahasiswa ke-" + (i + 1) + ": " + arrNilai[i]);
        }

        System.out.println("===============================");
        System.out.println("Nilai rata-rata : " + rataRata);
        System.out.println("Nilai tertinggi : " + tertinggi);
        System.out.println("Nilai terendah  : " + terendah);
        System.out.println("===============================");

    }
}
