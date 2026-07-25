import java.util.ArrayList;

public class SecurityLogger {

    // Menyimpan satu-satunya objek Singleton
    private static SecurityLogger instance;

    // Menyimpan daftar log
    private ArrayList<String> logs;

    // Constructor harus private
    private SecurityLogger() {
        logs = new ArrayList<>();
    }

    // Mengambil instance Singleton
    public static synchronized SecurityLogger getInstance() {
        if (instance == null) {
            instance = new SecurityLogger();
        }
        return instance;
    }

    // Method untuk mencatat log
    public synchronized void catatLog(String aksi) {
        logs.add(aksi);
        System.out.println("LOG: " + aksi);
    }

    // Mengambil semua log
    public ArrayList<String> getLogs() {
        return logs;
    }
}