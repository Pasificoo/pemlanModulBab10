import java.io.File;

public class CekUkuranFile {
    public static void main(String[] args) {
        File file = new File("contoh.txt"); // Ganti den

        if (file.exists()) {
            long bytes = file.length();
            if (bytes < 1024 * 1024) {
                System.out.println("Ukuran: " + (bytes / 1024.0) + " KB");
            } else {
                System.out.println("Ukuran: " + (bytes / (1024.0 * 1024.0)) + " MB");
            }
        } else {
            System.out.println("File tidak ditemukan.");
        }
    }
}