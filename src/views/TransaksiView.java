package views;

import java.time.LocalDate;
import models.Layanan;
import models.Pelanggan;
import models.Transaksi;
import services.TransaksiService;
import utils.FormatHelper;
import utils.InputHelper;

public class TransaksiView {
    private final TransaksiService transaksiService;

    public TransaksiView(TransaksiService transaksiService) {
        this.transaksiService = transaksiService;
    }

    public void formTambahTransaksi() {
        System.out.println("\n--- TAMBAH TRANSAKSI ---");

        // 1. Kategori Pencucian
        System.out.println("Pilih Kategori Pencucian:");
        System.out.println("1. Cuci Kering (Rp 5.000/kg)");
        System.out.println("2. Cuci Setrika (Rp 7.000/kg)");
        System.out.println("3. Setrika Saja (Rp 4.000/kg)");
        System.out.println("4. Cuci Basah (Rp 3.500/kg)");
        System.out.println("5. Satuan");
        int pilKategori = InputHelper.inputInt("Pilihan (1-5): ");

        String kategori;
        double hargaSatuan;
        String keteranganBarang = "-";
        double beratAtauJumlah;

        switch (pilKategori) {
            case 1:
                kategori = "Cuci Kering";
                hargaSatuan = 5000;
                beratAtauJumlah = InputHelper.inputDouble("Berat (kg): ");
                keteranganBarang = InputHelper.inputString("Keterangan tambahan: ");
                break;
            case 2:
                kategori = "Cuci Setrika";
                hargaSatuan = 7000;
                beratAtauJumlah = InputHelper.inputDouble("Berat (kg): ");
                keteranganBarang = InputHelper.inputString("Keterangan tambahan: ");
                break;
            case 3:
                kategori = "Setrika Saja";
                hargaSatuan = 4000;
                beratAtauJumlah = InputHelper.inputDouble("Berat (kg): ");
                keteranganBarang = InputHelper.inputString("Keterangan tambahan: ");
                break;
            case 4:
                kategori = "Cuci Basah";
                hargaSatuan = 3500;
                beratAtauJumlah = InputHelper.inputDouble("Berat (kg): ");
                keteranganBarang = InputHelper.inputString("Keterangan tambahan: ");
                break;
            case 5:
            default:
                kategori = "Satuan";
                keteranganBarang = InputHelper.inputString("Keterangan barang (misal: Bedcover/Jas): ");
                hargaSatuan = InputHelper.inputDouble("Tentukan harga satuan (Rp): ");
                beratAtauJumlah = InputHelper.inputDouble("Jumlah barang (pcs): ");
                break;
        }

        // 2. Pilih Layanan
        System.out.println("\nPilih Layanan:");
        System.out.println("1. Reguler (3 hari) - +Rp 0");
        System.out.println("2. Express (1 hari) - +Rp 5.000");
        System.out.println("3. Premium (6 jam)  - +Rp 12.000");
        int pilLayanan = InputHelper.inputInt("Pilihan (1-3): ");

        String jenisLayanan;
        if (pilLayanan == 2) {
            jenisLayanan = "Express (1 hari)";
        } else if (pilLayanan == 3) {
            jenisLayanan = "Premium (6 jam)";
        } else {
            jenisLayanan = "Reguler (3 hari)";
        }

        Layanan layanan = new Layanan(kategori, jenisLayanan, beratAtauJumlah, hargaSatuan, keteranganBarang);

        // 3. Metode Pengambilan
        System.out.println("\nMetode Pengambilan:");
        System.out.println("1. Diambil Sendiri");
        System.out.println("2. Diantar");
        int pilAmbil = InputHelper.inputInt("Pilihan (1-2): ");

        String metodePengambilan = "Diambil Sendiri";
        String kendaraanAntar = "-";
        double biayaAntar = 0;

        if (pilAmbil == 2) {
            metodePengambilan = "Diantar";
            System.out.println("Pilih Kendaraan Antar:");
            System.out.println("1. Motor (+Rp 5.000)");
            System.out.println("2. Mobil Pickup (+Rp 15.000)");
            int pilKendaraan = InputHelper.inputInt("Pilihan (1-2): ");
            if (pilKendaraan == 2) {
                kendaraanAntar = "Mobil Pickup";
                biayaAntar = 15000;
            } else {
                kendaraanAntar = "Motor";
                biayaAntar = 5000;
            }
        }

        // 4. Input Data Pelanggan (Tanggal Auto Generate)
        LocalDate tanggal = LocalDate.now();
        System.out.println("\nTanggal Transaksi (Auto): " + FormatHelper.formatTanggal(tanggal));
        String nama = InputHelper.inputString("Nama Pelanggan : ");
        String alamat = InputHelper.inputString("Alamat         : ");
        String noTelp = InputHelper.inputString("No Telp        : ");
        Pelanggan pelanggan = new Pelanggan(nama, alamat, noTelp);

        // 5. Payment
        System.out.println("\nMetode Pembayaran:");
        System.out.println("1. Cash");
        System.out.println("2. QRIS");
        int pilBayar = InputHelper.inputInt("Pilihan (1-2): ");
        String metodePembayaran = (pilBayar == 2) ? "QRIS" : "Cash";

        double totalHarga = layanan.hitungSubtotal() + biayaAntar;
        String idTransaksi = transaksiService.generateIdTransaksi();

        Transaksi transaksi = new Transaksi(
            idTransaksi, tanggal, pelanggan, layanan,
            metodePengambilan, kendaraanAntar, metodePembayaran, totalHarga
        );

        transaksiService.tambahTransaksi(transaksi);
        cetakNota(transaksi);
    }

    public void cetakNota(Transaksi trx) {
        System.out.println("\n==========================================");
        System.out.println("               NOTA LAUNDRY               ");
        System.out.println("==========================================");
        System.out.println("ID Transaksi : " + trx.getIdTransaksi());
        System.out.println("Tanggal      : " + FormatHelper.formatTanggal(trx.getTanggal()));
        System.out.println("Pelanggan    : " + trx.getPelanggan().getNama() + " (" + trx.getPelanggan().getNoTelp() + ")");
        System.out.println("Alamat       : " + trx.getPelanggan().getAlamat());
        System.out.println("------------------------------------------");
        System.out.println("Kategori     : " + trx.getLayanan().getKategori());
        System.out.println("Layanan      : " + trx.getLayanan().getJenisLayanan());
        System.out.println("Berat/Jumlah : " + trx.getLayanan().getBeratAtauJumlah());
        System.out.println("Keterangan   : " + trx.getLayanan().getKeteranganBarang());
        System.out.println("Pengambilan  : " + trx.getMetodePengambilan() + " (" + trx.getKendaraanAntar() + ")");
        System.out.println("Pembayaran   : " + trx.getMetodePembayaran());
        System.out.println("------------------------------------------");
        System.out.println("TOTAL HARGA  : " + FormatHelper.formatRupiah(trx.getTotalHarga()));
        System.out.println("==========================================\n");
    }
}