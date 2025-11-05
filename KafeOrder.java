import java.util.Scanner;

public class KafeOrder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah pesanan: ");
        int jumlahPesanan = input.nextInt();
        input.nextLine(); 

        String[] namaPesanan = new String[jumlahPesanan];
        double[] hargaPesanan = new double[jumlahPesanan];
        double totalBiaya = 0;

        for (int i = 0; i < jumlahPesanan; i++) {
            System.out.println("\nPesanan ke-" + (i + 1));
            System.out.print("Nama makanan/minuman: ");
            namaPesanan[i] = input.nextLine();

            System.out.print("Harga: Rp ");
            hargaPesanan[i] = input.nextDouble();
            input.nextLine(); 

            totalBiaya += hargaPesanan[i];
        }

        System.out.println("\n===============================");
        System.out.println("     DAFTAR PESANAN KAFE");
        System.out.println("===============================");

        for (int i = 0; i < jumlahPesanan; i++) {
            System.out.println((i + 1) + ". " + namaPesanan[i] + " - Rp " + hargaPesanan[i]);
        }

        System.out.println("===============================");
        System.out.println("Total biaya: Rp " + totalBiaya);
        System.out.println("===============================");

        input.close();
    }
}
