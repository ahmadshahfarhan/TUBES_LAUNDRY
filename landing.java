import java.util.Scanner;

public class landing {
    public static void Menu() {
        Scanner scanner = new Scanner(System.in);

        int batasPercobaan = 3;
        int indeksAkun = -1;

        System.out.println("==============================");
        System.out.println("    Login Aplikasi Loundry    ");
        System.out.println("==============================");

        for (int i = 1; i <= batasPercobaan; i++) {
            System.out.print("masukan nama: ");
            String nama = scanner.nextLine().trim();

            System.out.print("kata sandi: ");
            String sandi = scanner.nextLine();

            indeksAkun = PenyimpananAkun.login(nama, sandi);

            if (indeksAkun != -1) {
                System.out.println("\nlogin berhasil");
                System.out.println("nama : " + PenyimpananAkun.namaPegawai[indeksAkun]);
                System.out.println("role : " + PenyimpananAkun.role[indeksAkun]);
                break;
            } else {
                System.out.println("nama atau sandi salah. sisa percobaan: " + (batasPercobaan - i) + "\n");
            }
        }

        if (indeksAkun == -1) {
            System.out.println("login gagal setelah " + batasPercobaan + " percobaan.");
            return;
        }

        System.out.println("==============================");
        System.out.println("       APLIKASI LAUNDRY       ");
        System.out.println("==============================");
        System.out.println("1. Tambah Pelanggan");
        System.out.println("2. Data Pelanggan");
        System.out.println("3. Transaksi Laundry");
        System.out.println("4. Keluar");
        System.out.println("==============================");
    }
}