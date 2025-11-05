import java.util.Scanner;

public class ArrayRataNilai22 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        
        int jmlMhs = scn.nextInt();
        int nilaiMhs[] = new int[jmlMhs];
        int total = 0;
        double rata2;
        int jumlahMhsLulus = 0;

        System.out.println("===============================");
        
        for(int i = 0; i < nilaiMhs.length; i++) {
            System.out.print("Masukkan nilai Mahasiswa ke-"+ (i +1) + ": ");
            nilaiMhs[i] = scn.nextInt();
        }

        for(int i = 0; i < nilaiMhs.length; i++) {
            total += nilaiMhs[i];
        }
        System.out.println("\n===============================");
        
        rata2 = total / nilaiMhs.length;
        System.out.println("Rata-rata nilai mahasiswa adalah: " + rata2);

        System.out.println("\n===============================");

        for(int i = 0; i < nilaiMhs.length; i++) {
                if(nilaiMhs[i]  < 70) {
                    System.out.println("Mahasiswa ke-" + (i + 1) + " tidak lulus");
                    jumlahMhsLulus++;
                }
            }
        System.out.println("Jumlah mahasiswa yang lulus: " + jumlahMhsLulus);
    }
}
