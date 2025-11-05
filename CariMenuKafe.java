import java.util.Scanner;

public class CariMenuKafe {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        String[] menu = {
            "sego Goreng", 
            "Mie Goreng", 
            "Roti Bakar", 
            "Kentang Goreng", 
            "Teh Tarik", 
            "susu Jahe", 
            "Chocolate Ice"
        };

        System.out.println("===== DAFTAR MENU KAFE =====");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i]);
        }

        System.out.println("=============================");
        System.out.print("Masukkan nama makanan/minuman yang ingin dicari: ");
        String cari = scn.nextLine();

        boolean ditemukan = false;

        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(cari)) { 
                System.out.println("✅ " + menu[i] + " tersedia di menu (index ke-" + i + ").");
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Maaf, " + cari + " tidak ada di menu kami.");
        }

    }
}
