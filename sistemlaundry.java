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

    // iki constructor gae nyimpen data transaksi anyar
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

    // iki getter gae njupuk data pas riwayat ambek rekap
    public String getIdTransaksi() { return idTransaksi; }
    public String getTanggal() { return tanggal; }
    public String getNama() { return nama; }
    public int getTotalHarga() { return totalHarga; }

    // iki setter gae ngisi metode pembayaran pas tahap 3
    public void setMetodePembayaran(String metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }

    // iki method gae nyetak nota transaksi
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
    // wadah gae nyimpen kabeh data transaksi bareng-bareng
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
                    System.out.println("AHMAD SHAH FARHAN (NIM 108082600008)");
                    System.out.println("Rizky Hadistya Rahmatulloh (NIM 108082630001)");
                    System.out.println("Muhammad Reyfan Rizki Abidin (NIM 108082600017)");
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
                            System.out.println("3. Keluar");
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

        // iki bagian milih kategori umbah-umbah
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

        // iki bagian milih layanan blayyy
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

        // input data pelanggan ambek auto generate tanggal
        System.out.println("\n--- INPUT DATA PELANGGAN & CUCIAN ---");

        // nggawe tanggal otomatis dino iki (format: dd-MM-yyyy)
        LocalDate tanggalSekarang = LocalDate.now();
        DateTimeFormatter formatTanggal = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String tanggal = tanggalSekarang.format(formatTanggal);
        System.out.println("Tanggal Transaksi (Auto) : " + tanggal);

        // nglebokno jeneng pelanggan, gak oleh kosong
        String nama = "";
        while (nama.equals("")) {
            System.out.print("Nama Pelanggan           : ");
            nama = input.nextLine();
            if (nama.equals("")) {
                System.out.println("Nama tidak boleh kosong!");
            }
        }

        // nglebokno alamat, gak oleh kosong
        String alamat = "";
        while (alamat.equals("")) {
            System.out.print("Alamat                   : ");
            alamat = input.nextLine();
            if (alamat.equals("")) {
                System.out.println("Alamat tidak boleh kosong!");
            }
        }

        // nglebokno nomor telpon, gak oleh kosong
        String noTelp = "";
        while (noTelp.equals("")) {
            System.out.print("No. Telepon              : ");
            noTelp = input.nextLine();
            if (noTelp.equals("")) {
                System.out.println("No. Telepon tidak boleh kosong!");
            }
        }

        // nglebokno berat cucian (kg), kudu luwih teko 0 (nggawe titik lek desimal, contoh 2.5)
        float beratCucian = 0;
        boolean validBerat = false;
        while (!validBerat) {
            System.out.print("Berat Cucian (kg)        : ");
            beratCucian = Float.parseFloat(input.nextLine());
            if (beratCucian > 0) {
                validBerat = true;
            } else {
                System.out.println("Berat harus lebih dari 0 kg!");
            }
        }

        // nglebokno keterangan tambahan
        System.out.print("Keterangan (isi '-' jika tidak ada) : ");
        String keteranganInput = input.nextLine();
        if (keteranganInput.equals("")) {
            keteranganInput = "-";
        }

        // lek sakdurunge kategori satuan wis diisi keterangane, digabung nang kene
        if (keteranganBarang.equals("")) {
            keteranganBarang = keteranganInput;
        } else if (!keteranganInput.equals("-")) {
            keteranganBarang = keteranganBarang + " | Catatan: " + keteranganInput;
        }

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

        // 2. nentokno biaya tambahan teko jenis layanane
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

        // 3. ngitung subtotal ambek total rego
        int subtotalCucian = (int) (hargaSatuan * beratCucian);
        int totalHarga = subtotalCucian + biayaLayanan;

        // 4. nggawe ID transaksi otomatis (TRX 001, TRX 002, lan sak teruse)
        int nomorUrut = daftarTransaksi.size() + 1; 
        String idTransaksi = "";
        if (nomorUrut < 10) {
            idTransaksi = "TRX 00" + nomorUrut;
        } else if (nomorUrut < 100) {
            idTransaksi = "TRX 0" + nomorUrut;
        } else {
            idTransaksi = "TRX " + nomorUrut;
        }

        // diisi sementara disik sakdurunge digabung ambek pengambilan & pembayaran
        String metodePengambilan = "-";
        String metodePembayaran = "Belum dipilih";

        // 5. nyimpen data transaksi anyar nang njero ArrayList
        Transaksi transaksiBaru = new Transaksi(
            idTransaksi, tanggal, nama, alamat, noTelp,
            kategori, keteranganBarang, layanan, hargaSatuan,
            beratCucian, metodePengambilan, metodePembayaran, totalHarga
        );
        daftarTransaksi.add(transaksiBaru);

        // nampilno ringkasan itungan ambek info lek data wis kesimpen
        System.out.println("\n===== RINGKASAN PERHITUNGAN =====");
        System.out.println("ID Transaksi   : " + idTransaksi);
        System.out.println("Harga Satuan   : Rp" + hargaSatuan);
        System.out.println("Berat (kg)     : " + beratCucian + " kg");
        System.out.println("Subtotal       : Rp" + subtotalCucian);
        System.out.println("Biaya Layanan  : Rp" + biayaLayanan);
        System.out.println("Total Harga    : Rp" + totalHarga);
        System.out.println("---------------------------------");
        System.out.println("Data transaksi berhasil disimpan! (Total data tersimpan: " + daftarTransaksi.size() + ")");

        //milih cash opo qris karo cetak nota
        System.out.println("\n--- PILIH METODE PEMBAYARAN ---");
        boolean validPayment = false;
        int uangBayar = 0;
        int kembalian = 0;

        while (!validPayment) {
            System.out.println("1. Cash");
            System.out.println("2. QRIS");
            System.out.print("Pilih metode pembayaran (1-2): ");
            String pilihPayment = input.nextLine();

            switch (pilihPayment) {
                case "1":
                    metodePembayaran = "Cash";
                    boolean validUang = false;
                    while (!validUang) {
                        System.out.print("Masukkan nominal uang tunai (Rp): ");
                        uangBayar = Integer.parseInt(input.nextLine());
                        if (uangBayar >= totalHarga) {
                            kembalian = uangBayar - totalHarga;
                            validUang = true;
                        } else {
                            System.out.println("Uang tidak cukup! Total yang harus dibayar Rp" + totalHarga);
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

        // nganyari metode pembayaran nang data sing wis kesimpen nang ArrayList
        transaksiBaru.setMetodePembayaran(metodePembayaran);

        // nyetak nota transaksi
        transaksiBaru.cetakNota();
        if (metodePembayaran.equals("Cash")) {
            System.out.println("Uang Dibayar       : Rp" + uangBayar);
            System.out.println("Kembalian          : Rp" + kembalian);
            System.out.println("================================");
        }

        System.out.print("\nTekan Enter untuk kembali ke menu...");
        input.nextLine();
        System.out.println();
    }

    // iki gae Riwayat Transaksi
    public static void riwayatTransaksi(Scanner input) {
        System.out.println("\n================================");
        System.out.println("       RIWAYAT TRANSAKSI        ");
        System.out.println("================================");
        
        if (daftarTransaksi.isEmpty()) {
            System.out.println("belum ada riwayat Transaksi blayyy!");
        } else {

            for(int i = 0; i < daftarTransaksi.size(); i++) {

                Transaksi transaksi = daftarTransaksi.get(i);

                System.out.println("-------------------------------------");
                System.out.println("ID Transaksi : " + transaksi.getIdTransaksi());
                System.out.println("Tanggal : " + transaksi.getTanggal());
                System.out.println("Nama Pelanggan : " + transaksi.getNama());
                System.out.println("Total Harga : Rp" + transaksi.getTotalHarga());
                System.out.println("-------------------------------------");

            }

            System.out.println("total transaksi : " + daftarTransaksi.size());

        }

        System.out.print("\nTekan Enter untuk kembali ke menu...");
        input.nextLine();
        System.out.println();  

    }
}