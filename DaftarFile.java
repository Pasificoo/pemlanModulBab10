import java.io.File;

public class DaftarFile {
    public static void main(String[] args) {
        // Ganti path di bawah ini dengan lokasi folder yang ingin kamu cek
        String pathDirektori = "C:\\Users\\VICTUS\\OneDrive\\Dokumen\\VSCode\\PraktikumPemLan\\Modul Bab 10"; 
        File folder = new File(pathDirektori);

        if (folder.exists() && folder.isDirectory()) {
            
            File[] daftarFile = folder.listFiles();

            if (daftarFile != null) {
                System.out.println("Daftar file dalam folder " + pathDirektori + ":");
                
                for (File file : daftarFile) {
                    if (file.isFile()) {
                        System.out.println(" - " + file.getName());
                    }
                }
            }
        } else {
            System.out.println("Folder tidak ditemukan atau bukan direktori.");
        }
    }
}