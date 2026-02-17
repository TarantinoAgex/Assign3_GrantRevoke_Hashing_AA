package dao;

import model.User;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {
	static {
	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	    } catch (ClassNotFoundException e) {
	        throw new RuntimeException("MySQL JDBC Driver not found. Ensure mysql-connector-j jar is in WEB-INF/lib.", e);
	    }
	}


    private static final String DB_URL  = "jdbc:mysql://localhost:3306/assign3_db";
    private static final String DB_USER = "nets1038_w2026_AA";
    private static final String DB_PASS = "Agex2003";

    private Connection getConnection() throws Exception {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    // REQUIRED METHOD 1: INSERT (PreparedStatement)
    public boolean insertUser(User u) throws Exception {
        String sql = "INSERT INTO users (username, password_hash, mobile, email) VALUES (?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPasswordHash());
            ps.setString(3, u.getMobile());
            ps.setString(4, u.getEmail());

            return ps.executeUpdate() == 1;
        }
    }

    // REQUIRED METHOD 2: SELECT (PreparedStatement)
    public User selectByUsername(String username) throws Exception {
        String sql = "SELECT username, password_hash, mobile, email FROM users WHERE username = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;

                User u = new User();
                u.setUsername(rs.getString("username"));
                u.setPasswordHash(rs.getString("password_hash"));
                u.setMobile(rs.getString("mobile"));
                u.setEmail(rs.getString("email"));
                return u;
            }
        }
    }

    public boolean updateEmail(String username, String newEmail) throws Exception {
        String sql = "UPDATE users SET email = ? WHERE username = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, newEmail);
            ps.setString(2, username);
            return ps.executeUpdate() == 1;
        }
    }

    public boolean deleteByUsername(String username) throws Exception {
        String sql = "DELETE FROM users WHERE username = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            return ps.executeUpdate() == 1;
        }
    }
}
