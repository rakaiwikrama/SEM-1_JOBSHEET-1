import java.util.Scanner;

public class ArrayNilai22 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        int nilaiAkhir[] = new int[10];
        
            for(int i = 0;i < nilaiAkhir.length; i++) {
                System.out.print("Masukkan nilai akhir index ke-" + i + " : ");
                nilaiAkhir[i] = scn.nextInt();
            }
            System.out.println("\n=== Daftar Nilai ===");
            for(int i = 0; i < nilaiAkhir.length; i++) {
                if(nilaiAkhir[i] >= 70) {
                    System.out.println("Nilai akhir pada index ke- " + i + ": " + nilaiAkhir[i]);
                }
            }
            System.out.println("\n=== Daftar KELULUSAN ===");
            for(int i = 0; i < nilaiAkhir.length; i++) {
                if(nilaiAkhir[i] >= 70) {
                    System.out.println("Nilai akhir pada index ke- " + i + ": LULUS!!!");
                } else {
                    System.out.println("Nilai akhir pada index ke- " + i + ": TIDAK LULUS!!!");
                }
            }
    }   
}