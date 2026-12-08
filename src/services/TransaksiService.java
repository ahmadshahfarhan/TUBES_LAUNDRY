package services;

import java.util.ArrayList;
import java.util.List;
import models.Transaksi;

public class TransaksiService {
    private static final List<Transaksi> daftarTransaksi = new ArrayList<>();

    public void tambahTransaksi(Transaksi transaksi) {
        daftarTransaksi.add(transaksi);
    }

    public List<Transaksi> getSemuaTransaksi() {
        return daftarTransaksi;
    }

    public String generateIdTransaksi() {
        return String.format("TRX-%03d", daftarTransaksi.size() + 1);
    }
}