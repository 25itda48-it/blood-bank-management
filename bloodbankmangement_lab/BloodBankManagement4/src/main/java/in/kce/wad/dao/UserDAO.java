
package in.kce.wad.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import in.kce.wad.model.User;
import in.kce.wad.util.DBUtil;

public class UserDAO {

    // 1. REGISTER DONOR
    public boolean register(User u) {

        String sql = "INSERT INTO bloodbank_users "
                + "(username, password, email, blood_group, "
                + "last_donation, city, phone) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getBloodGroup());

            if (u.getLastDonation() == null ||
                    u.getLastDonation().trim().isEmpty()) {
                ps.setNull(5, java.sql.Types.DATE);
            } else {
                ps.setDate(5, Date.valueOf(u.getLastDonation()));
            }

            ps.setString(6, u.getCity());
            ps.setString(7, u.getPhone());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. LOGIN DONOR
    public boolean login(String username, String password) {

        String sql = "SELECT * FROM bloodbank_users "
                + "WHERE username = ? AND password = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 3. GET ALL DONORS
    public List<User> getAllUsers() {

        List<User> list = new ArrayList<>();

        String sql = "SELECT id, username, email, blood_group, "
                + "last_donation, city, phone "
                + "FROM bloodbank_users ORDER BY id";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User u = new User();

                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));
                u.setBloodGroup(rs.getString("blood_group"));

                Date donationDate = rs.getDate("last_donation");

                if (donationDate != null) {
                    u.setLastDonation(donationDate.toString());
                }

                u.setCity(rs.getString("city"));
                u.setPhone(rs.getString("phone"));

                list.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
