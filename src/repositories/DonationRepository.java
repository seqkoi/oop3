package repositories;

import entities.Donation;
import db.DBConnection;
import java.sql.*;

public class DonationRepository {

    public Donation create(Donation donation) throws SQLException {
        String sql = """
INSERT INTO donation (donor_id, charity_id, amount)
VALUES (?, ?, ?)
RETURNING id
""";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, donation.getDonorId());
            ps.setInt(2, donation.getCharityId());
            ps.setDouble(3, donation.getAmount());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                donation.setId(rs.getInt("id"));
            }
        }
        return donation;
    }
}
