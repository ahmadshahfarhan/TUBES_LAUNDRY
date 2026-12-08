package views;

import utils.InputHelper;

public class Landing {
    private final TransaksiView transaksiView;
    private final LaporanView laporanView;

    public Landing(TransaksiView transaksiView, LaporanView laporanView) {
        this.transaksiView = transaksiView;
        this.laporanView = laporanView;
    }

    public void tampilkanMenuUtama() {
        while (true) {
            System.out.println("=== DAFTAR MENU ===");
            System.out.println("1. Tambah Transaksi");
            System.out.println("2. Riwayat Transaksi (Transaksi Hari Ini)");
            System.out.println("3. Rekap Transaksi (Semua Transaksi)");
            System.out.println("0. Keluar");

            int pilihan = InputHelper.inputInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    transaksiView.formTambahTransaksi();
                    break;
                case 2:
                    laporanView.tampilkanRiwayatHariIni();
                    break;
                case 3:
                    laporanView.tampilkanRekapSemua();
                    break;
                case 0:
                    System.out.println("Terima kasih telah menggunakan Sistem Laundry.");
                    return;
                default:
                    System.out.println("Menu tidak valid!\n");
            }
        }
    }
}