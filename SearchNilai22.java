import java.util.Scanner;

public class SearchNilai22 {
    public static void main(String[] args) {
    Scanner scn = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jmlMhs = scn.nextInt();
        int[] arrNilai = new int[jmlMhs];
        System.out.print("masukan key yang dicari : ");
        int keyDicari = scn.nextInt();
        int key = keyDicari;
        
        int hasil = 0;

        System.out.println("===============================");

            for (int i = 0; i < arrNilai.length; i++) {
                System.out.print("Masukkan nilai Mahasiswa ke-"+ (i +1) + ": ");
                arrNilai[i] = scn.nextInt();
            }

            System.out.println("===============================");
            for (int i = 0; i < arrNilai.length; i++) {
                if (arrNilai[i] == key) {
                    hasil = i;
                    System.out.println("Nilai "+ key +" ketemu di index ke-: "+ (hasil+1));
                    break;
                } else {
                    System.out.println("Nilai yang dicari tidak ditemukan");
                    break;
                }
            }
            System.out.println("===============================");

    }
}
