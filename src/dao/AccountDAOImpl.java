/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DatabaseConfig;
import model.Account;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author PC
 */
public class AccountDAOImpl implements AccountDAO {

    private Account mapRow(ResultSet rs) throws SQLException {
        Account acc = new Account();
        acc.setId(rs.getInt("id"));
        acc.setUsername(rs.getString("username"));
        acc.setPassword(rs.getString("password"));
        acc.setEmail(rs.getString("email"));
        acc.setFullName(rs.getString("full_name"));
        acc.setRole(rs.getString("role"));
        acc.setActive(rs.getBoolean("is_active"));
        acc.setOtp(rs.getString("otp"));

        Timestamp otpExp = rs.getTimestamp("otp_expired_at");
        if (otpExp != null) {
            acc.setOtpExpiredAt(otpExp.toLocalDateTime());
        }

        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            acc.setCreatedAt(createdAt.toLocalDateTime());
        }

        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            acc.setUpdatedAt(updatedAt.toLocalDateTime());
        }

        return acc;
    }

    @Override
    public Account findByUsernameAndPassword(String username, String password) {
        String sql = "SELECT * FROM accounts WHERE username = ? AND password = ? AND is_active = 1";
        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }

        } catch (SQLException e) {
            System.out.println("Lỗi findByUsernameAndPassword: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Account findById(int id) {
        String sql = "SELECT * FROM accounts WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }

        } catch (SQLException e) {
            System.out.println("Lỗi findById: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Account findByUsername(String username) {
        String sql = "SELECT * FROM accounts WHERE username = ?";
        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }

        } catch (SQLException e) {
            System.out.println("Lỗi findByUsername: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Account findByEmail(String email) {
        String sql = "SELECT * FROM accounts WHERE email = ?";
        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }

        } catch (SQLException e) {
            System.out.println("Lỗi findByEmail: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Account> findAll() {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM accounts ORDER BY created_at DESC";
        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (SQLException e) {
            System.out.println("Lỗi findAll: " + e.getMessage());
        }
        return list;
    }

    @Override
    public List<Account> searchByKeyword(String keyword) {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM accounts "
                + "WHERE username LIKE ? OR email LIKE ? OR full_name LIKE ? "
                + "ORDER BY created_at DESC";
        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            String kw = "%" + keyword + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ps.setString(3, kw);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (SQLException e) {
            System.out.println("Lỗi searchByKeyword: " + e.getMessage());
        }
        return list;
    }

    @Override
    public boolean insert(Account account) {
        String sql = "INSERT INTO accounts (username, password, email, full_name, role, is_active) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, account.getUsername());
            ps.setString(2, account.getPassword());
            ps.setString(3, account.getEmail());
            ps.setString(4, account.getFullName());
            ps.setString(5, account.getRole());
            ps.setBoolean(6, account.isActive());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Lỗi insert: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Account account) {
        String sql = "UPDATE accounts SET email = ?, full_name = ?, role = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, account.getEmail());
            ps.setString(2, account.getFullName());
            ps.setString(3, account.getRole());
            ps.setInt(4, account.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Lỗi update: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM accounts WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Lỗi delete: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean setActive(int id, boolean isActive) {
        String sql = "UPDATE accounts SET is_active = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, isActive);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Lỗi setActive: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean saveOtp(int id, String otp, LocalDateTime expiredAt) {
        String sql = "UPDATE accounts SET otp = ?, otp_expired_at = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, otp);
            ps.setTimestamp(2, Timestamp.valueOf(expiredAt));
            ps.setInt(3, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Lỗi saveOtp: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean clearOtp(int id) {
        String sql = "UPDATE accounts SET otp = NULL, otp_expired_at = NULL WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Lỗi clearOtp: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updatePassword(int id, String newHashedPassword) {
        String sql = "UPDATE accounts SET password = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, newHashedPassword);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Lỗi updatePassword: " + e.getMessage());
            return false;
        }
    }
}
