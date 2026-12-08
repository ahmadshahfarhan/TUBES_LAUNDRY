public class PenyimpananAkun {
    public static String[] nama = {
        "sift1",
        "sift2",
        "boss"
    };

    public static String[] sandi = {
        "sift1",
        "sift2",
        "boss123"
    };

    public static String[] namaPegawai = {
        "pepeng",
        "farhan",
        "kiky"
    };

    public static String[] role = {
        "kasir 1",
        "kasir 2",
        "boss"
    };

    public static int login(String inputnama, String inputsandi) {
        for (int i = 0; i < nama.length; i++) {
            if (nama[i].equals(inputnama) && sandi[i].equals(inputsandi)) {
                return i;
            }
        }
        return -1;
    }
}