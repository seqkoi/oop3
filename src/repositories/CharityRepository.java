package repositories;
import entities.Charity;
import db.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CharityRepository {

    public Charity create(Charity charity) throws SQLException {
        String sql = "INSERT INTO Charity (name, category) VALUES (?, ?) RETURNING id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, charity.getName());
            ps.setString(2, charity.getCategory());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                charity.setId(rs.getInt("id"));
            }
        }
        return charity;
    }

    public List<Charity> findAll() throws SQLException {
        List<Charity> list = new ArrayList<>();
        String sql = "SELECT * FROM Charity";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Charity(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("category")
                ));
            }
        }
        return list;
    }
}
