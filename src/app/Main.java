package app;

import config.AppConfig;
import services.AuthService;
import services.LaporanService;
import services.TransaksiService;
import utils.InputHelper;
import views.Landing;
import views.LaporanView;
import views.LoginView;
import views.TransaksiView;

public class Main {
    public static void main(String[] args) {
        tampilkanHeaderKelompok();

        try {
            AuthService authService = new AuthService();
            TransaksiService transaksiService = new TransaksiService();
            LaporanService laporanService = new LaporanService(transaksiService);

            LoginView loginView = new LoginView(authService);
            TransaksiView transaksiView = new TransaksiView(transaksiService);
            LaporanView laporanView = new LaporanView(laporanService);
            Landing landing = new Landing(transaksiView, laporanView);

            boolean berhasilLogin = loginView.tampilkanLogin();
            if (berhasilLogin) {
                landing.tampilkanMenuUtama();
            } else {
                System.out.println("\nLogin gagal atau dibatalkan. Program berhenti.");
            }
        } catch (Exception e) {
            System.out.println("\nTerjadi kesalahan saat menjalankan program: " + e.getMessage());
            e.printStackTrace();
        } finally {
            InputHelper.closeScanner();
        }
    }

    private static void tampilkanHeaderKelompok() {
        System.out.println("==========================================");
        System.out.println("        " + AppConfig.APP_NAME.toUpperCase());
        System.out.println("==========================================");
        System.out.println("Identitas Kelompok:");
        for (int i = 0; i < AppConfig.IDENTITAS_KELOMPOK.length; i++) {
            System.out.println((i + 1) + ". " + AppConfig.IDENTITAS_KELOMPOK[i]);
        }
        System.out.println("==========================================\n");
    }
}