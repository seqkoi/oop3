package repositories;
import entities.Donor;
import db.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DonorRepository {

    public Donor create(Donor donor) throws SQLException {
        String sql = """
INSERT INTO donor (name, email)
VALUES (?, ?)
ON CONFLICT (email) DO UPDATE
SET name = EXCLUDED.name
RETURNING id
""";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, donor.getName());
            ps.setString(2, donor.getEmail());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                donor.setId(rs.getInt("id"));
            }
        }
        return donor;
    }

    public List<Donor> findAll() throws SQLException {
        List<Donor> list = new ArrayList<>();
        String sql = "SELECT * FROM Donor";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Donor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email")
                ));
            }
        }
        return list;
    }
}
