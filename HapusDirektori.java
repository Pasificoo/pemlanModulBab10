import java.io.File;

public class HapusDirektori {
    public static void main(String[] args) {
        File dir = new File("C:\\Users\\VICTUS\\OneDrive\\Hapus Ini");

        if (dir.exists()) {
            File[] files = dir.listFiles();
            if (files != null) {
                for (File file : files) {
                    file.delete();
                }
            }

            dir.delete();
            System.out.println("Direktori berhasil dihapus.");
        }
    }
}