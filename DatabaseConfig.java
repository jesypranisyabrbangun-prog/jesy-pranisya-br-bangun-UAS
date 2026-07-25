import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConfig {

    // Ganti jika nama database atau password berbeda
    private static final String URL = "jdbc:mysql://localhost:3306/bounty_list";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        try {
            // Memanggil driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Menghubungkan ke database
            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (Exception e) {
            System.out.println("Koneksi gagal!");
            e.printStackTrace();
            return null;
        }
    }
}