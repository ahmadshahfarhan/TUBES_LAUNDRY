import java.util.Scanner;

class Transaksi {
    private String idTransaksi;
    private String tanggal;
    private String nama;
    private String alamat;
    private String noTelp;
    private String kategori;
    private String keteranganBarang;
    private String layanan;
    private int hargaSatuan;
    private float beratCucian;
    private String metodePengambilan;
    private String metodePembayaran;
    private int totalHarga;
}

public class sistemlaundry {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String username = "admin";
        String password = "12345";

        boolean isMenu = true;
        while (isMenu) {
            System.out.println("================================");
            System.out.println("         SISTEM LAUNDRY         ");
            System.out.println("================================");
            System.out.println("1. Masuk ke Halaman Login");
            System.out.println("2. Keluar");
            System.out.println("================================");
            System.out.print("Pilih menu (1-2): ");
            String menuInput = input.nextLine();

            if (menuInput.equals("1")) {
                boolean isLogin = true;
                while (isLogin) {
                    System.out.println();
                    System.out.println("================================");
                    System.out.println("         HALAMAN LOGIN          ");
                    System.out.println("================================");
                    System.out.println("Identitas Kelompok : Bagusan yang tadi");
                    System.out.print("Username           : ");
                    String usernameInput = input.nextLine();
                    System.out.print("Password           : ");
                    String passwordInput = input.nextLine();

                    if (username.equals(usernameInput) && password.equals(passwordInput)) {
                        System.out.println("\nSelamat Datang Admin!!\n");
                        isLogin = false;

                        boolean isMenu2 = true;
                        while (isMenu2) {
                            System.out.println("================================");
                            System.out.println("          MENU LAUNDRY          ");
                            System.out.println("================================");
                            System.out.println();
                            System.out.println("1. Tambah Transaksi");
                            System.out.println("2. Riwayat Transaksi");
                            System.out.println("3. Rekap Transaksi");
                            System.out.println("4. Keluar");
                            System.out.println();
                            System.out.println("================================");
                            System.out.print("Pilih Menu : ");
                            String menuInput2 = input.nextLine();

                            switch (menuInput2) {
                                case "1":
                                    tambahTransaksi(input);
                                    break;

                                case "2":
                                    riwayatTransaksi(input);
                                    break;

                                case "3":
                                    rekapTransaksi(input);
                                    break;

                                case "4":
                                    System.out.println("\n------------------------");
                                    System.out.println("Logout Berhasil!");
                                    System.out.println("------------------------\n");
                                    isMenu2 = false;
                                    isMenu = true;
                                    break;

                                default:
                                    System.out.println("\n------------------------");
                                    System.out.println("Pilihan tidak valid! Silakan pilih 1 - 4.");
                                    System.out.println("------------------------\n");
                                    break;
                            }
                        }

                    } else {
                        System.out.println("\n------------------------");
                        System.out.println("Username atau Password Salah!");
                        System.out.println("------------------------\n");
                    }
                }

            } else if (menuInput.equals("2")) {
                System.out.println("\n------------------------");
                System.out.println("Sampai Jumpa Lagi!!");
                System.out.println("------------------------\n");
                System.exit(0);

            } else {
                System.out.println("\n------------------------");
                System.out.println("Masukan angka yang valid!");
                System.out.println("------------------------\n");
            }
        }
    }

    // iki gae tambah transaksi (hass)
    public static void tambahTransaksi(Scanner input) {
        System.out.println("\n================================");
        System.out.println("        TAMBAH TRANSAKSI        ");
        System.out.println("================================");

        //ini bagian kategori pencucian yahhhh 
        String kategori = "";
        String keteranganBarang = "";
        int hargaSatuan = 0;
        String layanan = "";

        boolean validKategori =  false;
        while (!validKategori) {
            System.out.println("pilih kategori pencucian :");
            System.out.println("1. cuci kering.");
            System.out.println("2. cuci setrika.");
            System.out.println("3. setrika saja.");
            System.out.println("4. cuci basah.");
            System.out.println("5. satuan.");
            System.out.println("masukan pilihan (1-5):");
            String pilihKategori = input.nextLine();

            switch(pilihKategori) {
            case "1" : kategori = "cuci kering"; validKategori = true; break;
            case "2" : kategori = "cuci setrika"; validKategori = true; break;
            case "3" : kategori = "setrika saja"; validKategori = true; break;
            case "4" : kategori = "cuci basah"; validKategori = true; break;
            case "5" : kategori = "satuan"; validKategori = true; break;
            default:
                System.out.println("pilihan tidak valid! blayy silahkan masukan angka 1-5. \n");
            }
        }

        if (kategori.equalsIgnoreCase("satuan")) {
            System.out.println("masukan keterangan barang (semisal: badcover, karpet, sepatu dll) :");
            keteranganBarang = input.nextLine();

            System.out.println("tentukan harga satuan (Rp) contoh (12000):");
            hargaSatuan = Integer.parseInt(input.nextLine());
        }


        // ini bagian layanann blayyy
        boolean validLayanan = false;
        while (!validLayanan) {
            System.out.println("\n pilih layanan: ");
            System.out.println("1. reguler (3 hari)");
            System.out.println("2. express (1hari)");
            System.out.println("3. premium (6 jam)");
            System.out.println("masukan pilihan (1-3)");
            String pilihLayanan = input.nextLine();

            switch (pilihLayanan) {
            case "1" : layanan = "reguler (3 hari)"; validLayanan = true; break;
            case "2" : layanan = "express (1 hari)"; validLayanan = true; break;
            case "3" : layanan = "premium (6 jam)"; validLayanan = true; break;
            default:
            System.out.println("pilihan tidak valid blayy silahkan masukan angka 1-3.");  
            }
        }

        // iki aku tampilno hasil sementara data kategori pencucian ambek layanan
        System.out.println("\n =====data sementara=====");
        System.out.println("ketegori : " + kategori);
        if(kategori.equalsIgnoreCase("satuan")) {
            System.out.println("barang : " + keteranganBarang);
            System.out.println("harga  : Rp" + hargaSatuan);
        }
        System.out.println("layanan : " +layanan);
        System.out.println("\n tekan enter untuk kembali ke menu");
        input.nextLine();
        System.out.println();
    }

    // iki gae Riwayat Transaksi
    public static void riwayatTransaksi(Scanner input) {
        System.out.println("\n================================");
        System.out.println("       RIWAYAT TRANSAKSI        ");
        System.out.println("================================");
        System.out.println("isi en nak kene kode mu");
        System.out.print("\nTekan Enter untuk kembali ke menu");
        input.nextLine();
        System.out.println();
    }

    // iki gae Rekap Transaksi
    public static void rekapTransaksi(Scanner input) {
        System.out.println("\n================================");
        System.out.println("        REKAP TRANSAKSI         ");
        System.out.println("================================");
        System.out.println("isi en nak kene kode mu");
        System.out.print("\nTekan Enter untuk kembali ke menu");
        input.nextLine();
        System.out.println();
    }
}