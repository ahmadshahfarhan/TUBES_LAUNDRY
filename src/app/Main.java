package app;

import services.AuthService;
import services.LaporanService;
import services.TransaksiService;
import views.Landing;
import views.LaporanView;
import views.LoginView;
import views.TransaksiView;

public class Main {
    public static void main(String[] args) {
        AuthService authService = new AuthService();
        TransaksiService transaksiService = new TransaksiService();
        LaporanService laporanService = new LaporanService(transaksiService);

        LoginView loginView = new LoginView(authService);
        TransaksiView transaksiView = new TransaksiView(transaksiService);
        LaporanView laporanView = new LaporanView(laporanService);
        Landing landing = new Landing(transaksiView, laporanView);

        if (loginView.tampilkanLogin()) {
            landing.tampilkanMenuUtama();
        }
    }
}