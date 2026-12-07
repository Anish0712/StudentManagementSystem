
package com.sms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.sms.model.Admin;
import com.sms.util.DBConnection;
import com.sms.util.PasswordUtil;

public class AdminDAO {

    // Register Admin
    public boolean registerAdmin(Admin admin) {

        String sql = "INSERT INTO admins (name, username, password) VALUES (?, ?, ?)";

        String hashedPassword =
                PasswordUtil.hashPassword(admin.getPassword());

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, admin.getName());
            ps.setString(2, admin.getUsername());
            ps.setString(3, hashedPassword);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Admin Registration Error: " + e.getMessage());
            return false;
        }
    }

    // Login Admin
    public Admin loginAdmin(String username, String password) {

        String sql = "SELECT * FROM admins WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String storedPassword = rs.getString("password");

                    boolean passwordMatches =
                            PasswordUtil.verifyPassword(
                                    password, storedPassword);

                    if (passwordMatches) {

                        Admin admin = new Admin();

                        admin.setId(rs.getInt("id"));
                        admin.setName(rs.getString("name"));
                        admin.setUsername(rs.getString("username"));
                        admin.setPassword(storedPassword);

                        return admin;
                    }
                }
            }

        } catch (SQLException e) {

            System.out.println("Admin Login Error: " + e.getMessage());
        }

        return null;
    }
}
