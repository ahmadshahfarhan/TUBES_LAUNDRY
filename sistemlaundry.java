import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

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

    // Constructor untuk menyimpan data transaksi baru
    public Transaksi(String idTransaksi, String tanggal, String nama, String alamat, String noTelp,
                     String kategori, String keteranganBarang, String layanan, int hargaSatuan,
                     float beratCucian, String metodePengambilan, String metodePembayaran, int totalHarga) {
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

    // Getter untuk kebutuhan Riwayat & Rekap
    public String getIdTransaksi() { return idTransaksi; }
    public String getTanggal() { return tanggal; }
    public String getNama() { return nama; }
    public int getTotalHarga() { return totalHarga; }

    // Setter untuk Tahap 3 (Pilih Payment)
    public void setMetodePembayaran(String metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }

    // Method Cetak Nota (Tahap 3)
    public void cetakNota() {
        System.out.println("\n================================");
        System.out.println("         NOTA TRANSAKSI         ");
        System.out.println("================================");
        System.out.println("ID Transaksi       : " + idTransaksi);
        System.out.println("Tanggal            : " + tanggal);
        System.out.println("Nama Lengkap       : " + nama);
        System.out.println("Alamat Rumah       : " + alamat);
        System.out.println("Nomor Telepon      : " + noTelp);
        System.out.println("--------------------------------");
        System.out.println("Kategori           : " + kategori);
        System.out.println("Keterangan         : " + keteranganBarang);
        System.out.println("Layanan            : " + layanan);
        System.out.println("Harga Satuan       : Rp" + hargaSatuan);
        System.out.println("Berat (kg)         : " + beratCucian + " kg");
        System.out.println("Metode Pengambilan : " + metodePengambilan);
        System.out.println("Metode Pembayaran  : " + metodePembayaran);
        System.out.println("--------------------------------");
        System.out.println("TOTAL HARGA        : Rp" + totalHarga);
        System.out.println("================================");
        System.out.println("  Terima kasih telah laundry!   ");
        System.out.println("================================");
    }
}

public class sistemlaundry {
    // Penyimpanan bersama untuk seluruh data transaksi
    static ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();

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

        // ini bagian kategori pencucian yahhhh
        String kategori = "";
        String keteranganBarang = "";
        int hargaSatuan = 0;
        String layanan = "";

        boolean validKategori = false;
        while (!validKategori) {
            System.out.println("pilih kategori pencucian :");
            System.out.println("1. cuci kering.");
            System.out.println("2. cuci setrika.");
            System.out.println("3. setrika saja.");
            System.out.println("4. cuci basah.");
            System.out.println("5. satuan.");
            System.out.print("masukan pilihan (1-5): ");
            String pilihKategori = input.nextLine();

            switch (pilihKategori) {
                case "1":
                    kategori = "cuci kering";
                    validKategori = true;
                    break;
                case "2":
                    kategori = "cuci setrika";
                    validKategori = true;
                    break;
                case "3":
                    kategori = "setrika saja";
                    validKategori = true;
                    break;
                case "4":
                    kategori = "cuci basah";
                    validKategori = true;
                    break;
                case "5":
                    kategori = "satuan";
                    validKategori = true;
                    break;
                default:
                    System.out.println("pilihan tidak valid! blayy silahkan masukan angka 1-5.\n");
            }
        }

        if (kategori.equalsIgnoreCase("satuan")) {
            System.out.print("masukan keterangan barang (semisal: badcover, karpet, sepatu dll) : ");
            keteranganBarang = input.nextLine();

            System.out.print("tentukan harga satuan (Rp) contoh (12000): ");
            hargaSatuan = Integer.parseInt(input.nextLine());
        }

        // ini bagian layanann blayyy
        boolean validLayanan = false;
        while (!validLayanan) {
            System.out.println("\npilih layanan:");
            System.out.println("1. reguler (3 hari)");
            System.out.println("2. express (1 hari)");
            System.out.println("3. premium (6 jam)");
            System.out.print("masukan pilihan (1-3): ");
            String pilihLayanan = input.nextLine();

            switch (pilihLayanan) {
                case "1":
                    layanan = "reguler (3 hari)";
                    validLayanan = true;
                    break;
                case "2":
                    layanan = "express (1 hari)";
                    validLayanan = true;
                    break;
                case "3":
                    layanan = "premium (6 jam)";
                    validLayanan = true;
                    break;
                default:
                    System.out.println("pilihan tidak valid blayy silahkan masukan angka 1-3.");
            }
        }

        // === TAHAP 1: INPUT DATA TRANSAKSI & AUTO-GENERATE TANGGAL ===
        System.out.println("\n--- INPUT DATA PELANGGAN & CUCIAN ---");

        // Auto-generate tanggal hari ini (format: dd-MM-yyyy)
        LocalDate tanggalSekarang = LocalDate.now();
        DateTimeFormatter formatTanggal = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String tanggal = tanggalSekarang.format(formatTanggal);
        System.out.println("Tanggal Transaksi (Auto) : " + tanggal);

        // Input Nama (tidak boleh kosong)
        String nama = "";
        while (nama.isEmpty()) {
            System.out.print("Nama Pelanggan           : ");
            nama = input.nextLine().trim();
            if (nama.isEmpty()) {
                System.out.println("Nama tidak boleh kosong!");
            }
        }

        // Input Alamat (tidak boleh kosong)
        String alamat = "";
        while (alamat.isEmpty()) {
            System.out.print("Alamat                   : ");
            alamat = input.nextLine().trim();
            if (alamat.isEmpty()) {
                System.out.println("Alamat tidak boleh kosong!");
            }
        }

        // Input Nomor Telepon (tidak boleh kosong)
        String noTelp = "";
        while (noTelp.isEmpty()) {
            System.out.print("No. Telepon              : ");
            noTelp = input.nextLine().trim();
            if (noTelp.isEmpty()) {
                System.out.println("No. Telepon tidak boleh kosong!");
            }
        }

        // Input Berat Cucian dalam kg (validasi angka > 0)
        float beratCucian = 0;
        boolean validBerat = false;
        while (!validBerat) {
            System.out.print("Berat Cucian (kg)        : ");
            String inputBerat = input.nextLine().trim().replace(",", ".");
            try {
                beratCucian = Float.parseFloat(inputBerat);
                if (beratCucian > 0) {
                    validBerat = true;
                } else {
                    System.out.println("Berat harus lebih dari 0 kg!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid! Masukkan angka (contoh: 2.5).");
            }
        }

        // Input Keterangan tambahan
        System.out.print("Keterangan (isi '-' jika tidak ada) : ");
        String keteranganInput = input.nextLine().trim();
        if (keteranganInput.isEmpty()) {
            keteranganInput = "-";
        }

        // Gabungkan jika sebelumnya kategori satuan sudah mengisi keteranganBarang
        if (keteranganBarang.isEmpty()) {
            keteranganBarang = keteranganInput;
        } else if (!keteranganInput.equals("-")) {
            keteranganBarang = keteranganBarang + " | Catatan: " + keteranganInput;
        }
        // === AKHIR TAHAP 1 ===

        // === TAHAP 2: HITUNG TOTAL HARGA & SIMPAN DATA TRANSAKSI ===
        // 1. Tentukan harga per kg untuk kategori selain satuan
        if (!kategori.equalsIgnoreCase("satuan")) {
            switch (kategori) {
                case "cuci kering":
                    hargaSatuan = 7000;
                    break;
                case "cuci setrika":
                    hargaSatuan = 8000;
                    break;
                case "setrika saja":
                    hargaSatuan = 5000;
                    break;
                case "cuci basah":
                    hargaSatuan = 6000;
                    break;
            }
        }

        // 2. Tentukan biaya tambahan berdasarkan kecepatan layanan
        int biayaLayanan = 0;
        switch (layanan) {
            case "reguler (3 hari)":
                biayaLayanan = 0;
                break;
            case "express (1 hari)":
                biayaLayanan = 5000;
                break;
            case "premium (6 jam)":
                biayaLayanan = 10000;
                break;
        }

        // 3. Hitung subtotal dan total harga
        int subtotalCucian = Math.round(hargaSatuan * beratCucian);
        int totalHarga = subtotalCucian + biayaLayanan;

        // 4. Generate ID transaksi otomatis (TRX 001, TRX 002, dst.)
        String idTransaksi = String.format("TRX %03d", daftarTransaksi.size() + 1);

        // Placeholder sementara sebelum digabung dengan pengambilan & Tahap 3 (payment)
        String metodePengambilan = "-";
        String metodePembayaran = "Belum dipilih";

        // 5. Simpan objek transaksi ke dalam ArrayList
        Transaksi transaksiBaru = new Transaksi(
            idTransaksi, tanggal, nama, alamat, noTelp,
            kategori, keteranganBarang, layanan, hargaSatuan,
            beratCucian, metodePengambilan, metodePembayaran, totalHarga
        );
        daftarTransaksi.add(transaksiBaru);

        // Tampilkan ringkasan perhitungan & status penyimpanan
        System.out.println("\n===== RINGKASAN PERHITUNGAN =====");
        System.out.println("ID Transaksi   : " + idTransaksi);
        System.out.println("Harga Satuan   : Rp" + hargaSatuan);
        System.out.println("Berat (kg)     : " + beratCucian + " kg");
        System.out.println("Subtotal       : Rp" + subtotalCucian);
        System.out.println("Biaya Layanan  : Rp" + biayaLayanan);
        System.out.println("Total Harga    : Rp" + totalHarga);
        System.out.println("---------------------------------");
        System.out.println("Data transaksi berhasil disimpan! (Total data tersimpan: " + daftarTransaksi.size() + ")");
        // === AKHIR TAHAP 2 ===

        // === TAHAP 3: PILIH PAYMENT (CASH / QRIS) & CETAK NOTA ===
        System.out.println("\n--- PILIH METODE PEMBAYARAN ---");
        boolean validPayment = false;
        int uangBayar = 0;
        int kembalian = 0;

        while (!validPayment) {
            System.out.println("1. Cash");
            System.out.println("2. QRIS");
            System.out.print("Pilih metode pembayaran (1-2): ");
            String pilihPayment = input.nextLine().trim();

            switch (pilihPayment) {
                case "1":
                    metodePembayaran = "Cash";
                    boolean validUang = false;
                    while (!validUang) {
                        System.out.print("Masukkan nominal uang tunai (Rp): ");
                        try {
                            uangBayar = Integer.parseInt(input.nextLine().trim());
                            if (uangBayar >= totalHarga) {
                                kembalian = uangBayar - totalHarga;
                                validUang = true;
                            } else {
                                System.out.println("Uang tidak cukup! Total yang harus dibayar Rp" + totalHarga);
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Input tidak valid! Masukkan nominal angka (contoh: 50000).");
                        }
                    }
                    validPayment = true;
                    break;

                case "2":
                    metodePembayaran = "QRIS";
                    System.out.println("\nSilakan scan QRIS untuk membayar sebesar Rp" + totalHarga);
                    System.out.print("Tekan Enter jika pembayaran QRIS sudah berhasil...");
                    input.nextLine();
                    validPayment = true;
                    break;

                default:
                    System.out.println("Pilihan tidak valid! Masukkan angka 1 atau 2.\n");
                    break;
            }
        }

        // Update metode pembayaran pada objek yang sudah tersimpan di ArrayList
        transaksiBaru.setMetodePembayaran(metodePembayaran);

        // Cetak nota transaksi
        transaksiBaru.cetakNota();
        if (metodePembayaran.equals("Cash")) {
            System.out.println("Uang Dibayar       : Rp" + uangBayar);
            System.out.println("Kembalian          : Rp" + kembalian);
            System.out.println("================================");
        }
        // === AKHIR TAHAP 3 ===

        System.out.print("\nTekan Enter untuk kembali ke menu...");
        input.nextLine();
        System.out.println();
    }

    // iki gae Riwayat Transaksi
    public static void riwayatTransaksi(Scanner input) {
        System.out.println("\n================================");
        System.out.println("       RIWAYAT TRANSAKSI        ");
        System.out.println("================================");
        System.out.println("isi en nak kene kode mu");
        System.out.print("\nTekan Enter untuk kembali ke menu...");
        input.nextLine();
        System.out.println();
    }

    // iki gae Rekap Transaksi
    public static void rekapTransaksi(Scanner input) {
        System.out.println("\n================================");
        System.out.println("        REKAP TRANSAKSI         ");
        System.out.println("================================");
        System.out.println("isi en nak kene kode mu");
        System.out.print("\nTekan Enter untuk kembali ke menu...");
        input.nextLine();
        System.out.println();
    }
}