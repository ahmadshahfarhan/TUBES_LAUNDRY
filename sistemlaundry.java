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

    public Transaksi(String idTransaksi, String tanggal, String nama, String alamat, String noTelp, String kategori, String keteranganBarang, String layanan, int hargaSatuan, float beratCucian, String metodePengambilan, String metodePembayaran, int totalHarga) {
        this.idTransaksi = idTransaksi;
        this.tanggal = tanggal;
        this.nama = nama;
        this.alamat = alamat;
        this.noTelp = noTelp;
        this.kategori = kategori;
        this.keteranganBarang = keteranganBarang;
        this.layanan = layanan;
        this.hargaSatuan = hargaSatuan;
        this.beratCucian = beratCucian;
        this.metodePengambilan = metodePengambilan;
        this.metodePembayaran = metodePembayaran;
        this.totalHarga = totalHarga;
    }

    public void cetakNota() {
        System.out.println("==============");
        System.out.println("INVOICE " + idTransaksi);
        System.out.println("==============");
        System.out.println("Transaksi          : " + idTransaksi);
        System.out.println("Tanggal            : " + tanggal);
        System.out.println("Nama Lengkap       : " + nama);
        System.out.println("Alamat Rumah       : " + alamat);
        System.out.println("Nomor Telpon       : " + noTelp);
        System.out.println("Kategori           : " + kategori);
        System.out.println("Keterangan         : " + keteranganBarang);
        System.out.println("Layanan            : " + layanan);
        System.out.println("Harga              : " + hargaSatuan);
        System.out.println("Berat (kg)         : " + beratCucian);
        System.out.println("Metode Pengambilan : " + metodePengambilan);
        System.out.println("Metode Pembayaran  : " + metodePembayaran);
        System.out.println("Total Harga        : " + totalHarga);
    }
}

public class sistemlaundry {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Transaksi cust1 = new Transaksi("TRX 001", "02-02-2026", "Fahreziuy", "gedangan", "082380238522", "cuci kering", "-", "express", 10000, 20.5f, "diantar", "qris", 10000);
        Transaksi cust2 = new Transaksi("TRX 002", "03-02-2026", "Budi Santoso", "Jl. Merdeka No. 12", "081234567890", "cuci setrika", "-", "reguler", 8000, 3.5f, "diambil sendiri", "cash", 28000);
        Transaksi cust3 = new Transaksi("TRX 003", "04-02-2026", "Siti Aminah", "Perum Griya Asri Blok B3", "085678901234", "satuan", "Bed cover ukuran king", "premium", 35000, 1.0f, "diantar", "qris", 35000);
        Transaksi cust4 = new Transaksi("TRX 004", "05-02-2026", "Andi Pratama", "Jl. Ahmad Yani No. 45", "082198765432", "setrika saja", "-", "reguler", 5000, 4.0f, "diambil sendiri", "cash", 20000);
        Transaksi cust5 = new Transaksi("TRX 005", "06-02-2026", "Dewi Lestari", "Jl. Diponegoro No. 8", "087712345678", "cuci basah", "Jangan pakai pewangi", "express", 6000, 2.5f, "diantar", "qris", 15000);
        Transaksi cust6 = new Transaksi("TRX 006", "07-02-2026", "Raka Wijaya", "Perum Taman Indah No. 21", "089654321098", "satuan", "Jas kantor 2 pcs", "express", 25000, 2.0f, "diambil sendiri", "cash", 50000);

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

    // iki gae tambah transaksi 
    public static void tambahTransaksi(Scanner input) {
        System.out.println("\n================================");
        System.out.println("        TAMBAH TRANSAKSI        ");
        System.out.println("================================");
        System.out.println("isi en nak kene kode mu");
        System.out.print("\nTekan Enter untuk kembali ke menu");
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