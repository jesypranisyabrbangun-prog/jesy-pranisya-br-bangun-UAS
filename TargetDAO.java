import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class TargetDAO {

    // Menyimpan data ke database
    public void simpanTarget(Target t) {

        String sql = "INSERT INTO bounty_list (nama_target, harga_bounty) VALUES (?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getNamaTarget());
            ps.setInt(2, t.getHargaBounty());

            ps.executeUpdate();

            // Mencatat log
            SecurityLogger.getInstance().catatLog("Target ditambahkan: " + t.getNamaTarget());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Mengambil semua data dari database
    public ArrayList<Target> getSemuaTarget() {

        ArrayList<Target> daftar = new ArrayList<>();

        String sql = "SELECT * FROM bounty_list";

        try (Connection conn = DatabaseConfig.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Target t = new Target();

                t.setId(rs.getInt("id"));
                t.setNamaTarget(rs.getString("nama_target"));
                t.setHargaBounty(rs.getInt("harga_bounty"));

                daftar.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return daftar;
    }
}