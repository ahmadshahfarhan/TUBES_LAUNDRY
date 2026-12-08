package views;

import java.util.List;
import models.Transaksi;
import services.LaporanService;
import utils.FormatHelper;

public class LaporanView {
    private final LaporanService laporanService;

    public LaporanView(LaporanService laporanService) {
        this.laporanService = laporanService;
    }

    public void tampilkanRiwayatHariIni() {
        List<Transaksi> list = laporanService.getTransaksiHariIni();
        System.out.println("\n=== RIWAYAT TRANSAKSI (HARI INI) ===");
        cetakTabelTransaksi(list);
    }

    public void tampilkanRekapSemua() {
        List<Transaksi> list = laporanService.getRekapSemuaTransaksi();
        System.out.println("\n=== REKAP TRANSAKSI (SEMUA) ===");
        cetakTabelTransaksi(list);
    }

    private void cetakTabelTransaksi(List<Transaksi> list) {
        if (list.isEmpty()) {
            System.out.println("Belum ada data transaksi.\n");
            return;
        }

        for (Transaksi trx : list) {
            System.out.printf("[%s] %s | %s | %s (%s) | %s | %s\n",
                trx.getIdTransaksi(),
                FormatHelper.formatTanggal(trx.getTanggal()),
                trx.getPelanggan().getNama(),
                trx.getLayanan().getKategori(),
                trx.getLayanan().getJenisLayanan(),
                trx.getMetodePembayaran(),
                FormatHelper.formatRupiah(trx.getTotalHarga())
            );
        }
        System.out.println("------------------------------------------");
        System.out.println("Total Pendapatan: " + FormatHelper.formatRupiah(laporanService.hitungTotalPendapatan(list)));
        System.out.println("==========================================\n");
    }
}