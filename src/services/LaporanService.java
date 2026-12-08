package services;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import models.Transaksi;

public class LaporanService {
    private final TransaksiService transaksiService;

    public LaporanService(TransaksiService transaksiService) {
        this.transaksiService = transaksiService;
    }

    public List<Transaksi> getTransaksiHariIni() {
        List<Transaksi> hasil = new ArrayList<>();
        LocalDate hariIni = LocalDate.now();
        for (Transaksi trx : transaksiService.getSemuaTransaksi()) {
            if (trx.getTanggal().equals(hariIni)) {
                hasil.add(trx);
            }
        }
        return hasil;
    }

    public List<Transaksi> getRekapSemuaTransaksi() {
        return transaksiService.getSemuaTransaksi();
    }

    public double hitungTotalPendapatan(List<Transaksi> list) {
        double total = 0;
        for (Transaksi trx : list) {
            total += trx.getTotalHarga();
        }
        return total;
    }
}