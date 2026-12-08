package views;

import config.AppConfig;
import services.AuthService;
import utils.InputHelper;

public class LoginView {
    private final AuthService authService;

    public LoginView(AuthService authService) {
        this.authService = authService;
    }

    public boolean tampilkanLogin() {
        System.out.println("==== " + AppConfig.APP_NAME + " ====\n");
        System.out.println("identitas kelompok:");
        for (String anggota : AppConfig.IDENTITAS_KELOMPOK) {
            System.out.println(anggota);
        }
        System.out.println();

        while (true) {
            String username = InputHelper.inputString("username: ");
            String password = InputHelper.inputString("password: ");
            System.out.println("\n========================\n");

            if (authService.login(username, password)) {
                System.out.println("Login berhasil!\n");
                return true;
            } else {
                System.out.println("username/password salah\n");
            }
        }
    }
}