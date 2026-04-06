/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.AccountDAO;
import dao.AccountDAOImpl;
import model.Account;
import util.EmailUtil;
import util.PasswordUtil;
import util.ValidationUtil;

import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author PC
 */
public class AccountServiceImpl implements AccountService {

    private final AccountDAO dao = new AccountDAOImpl();

    // ===== ĐĂNG NHẬP =====
    @Override
    public Account login(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            return null;
        }
        if (password == null || password.isEmpty()) {
            return null;
        }

        String hashed = PasswordUtil.hashMD5(password);
        return dao.findByUsernameAndPassword(username.trim(), hashed);
    }

    // ===== TÌM KIẾM =====
    @Override
    public Account findById(int id) {
        return dao.findById(id);
    }

    @Override
    public Account findByUsername(String username) {
        return dao.findByUsername(username);
    }

    @Override
    public Account findByEmail(String email) {
        return dao.findByEmail(email);
    }

    @Override
    public List<Account> findAll() {
        return dao.findAll();
    }

    @Override
    public List<Account> searchByKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return dao.findAll();
        }
        return dao.searchByKeyword(keyword.trim());
    }

    // ===== THÊM TÀI KHOẢN =====
    @Override
    public String addAccount(String username, String password, String email,
            String fullName, String role) {
        String error = ValidationUtil.validateNewAccount(username, password, email, fullName);
        if (error != null) {
            return error;
        }

        if (dao.findByUsername(username.trim()) != null) {
            return "Username '" + username + "' đã tồn tại";
        }

        if (dao.findByEmail(email.trim()) != null) {
            return "Email '" + email + "' đã được sử dụng";
        }

        Account account = new Account(
                username.trim(),
                PasswordUtil.hashMD5(password),
                email.trim(),
                fullName.trim(),
                role
        );

        return dao.insert(account) ? null : "Lỗi hệ thống, không thể thêm tài khoản";
    }

    // ===== CẬP NHẬT TÀI KHOẢN =====
    @Override
    public String updateAccount(int id, String email, String fullName, String role) {
        if (!ValidationUtil.isValidEmail(email)) {
            return "Email không đúng định dạng";
        }
        if (!ValidationUtil.isValidFullName(fullName)) {
            return "Họ tên không được để trống";
        }

        Account existing = dao.findByEmail(email.trim());
        if (existing != null && existing.getId() != id) {
            return "Email '" + email + "' đã được sử dụng bởi tài khoản khác";
        }

        Account account = new Account();
        account.setId(id);
        account.setEmail(email.trim());
        account.setFullName(fullName.trim());
        account.setRole(role);

        return dao.update(account) ? null : "Lỗi hệ thống, không thể cập nhật tài khoản";
    }

    // ===== XÓA TÀI KHOẢN =====
    @Override
    public String deleteAccount(int id, Account currentUser) {
        if (currentUser.getId() == id) {
            return "Không thể xóa tài khoản đang đăng nhập";
        }

        Account target = dao.findById(id);
        if (target == null) {
            return "Tài khoản không tồn tại";
        }

        if ("ADMIN".equals(target.getRole())) {
            return "Không thể xóa tài khoản ADMIN";
        }

        return dao.delete(id) ? null : "Lỗi hệ thống, không thể xóa tài khoản";
    }

    // ===== KHÓA / MỞ KHÓA =====
    @Override
    public boolean setActive(int id, boolean isActive) {
        return dao.setActive(id, isActive);
    }

    // ===== ĐỔI MẬT KHẨU =====
    @Override
    public String changePassword(int id, String oldPassword, String newPassword) {
        if (!ValidationUtil.isValidPassword(newPassword)) {
            return "Mật khẩu mới phải có ít nhất 6 ký tự";
        }

        Account account = dao.findById(id);
        if (account == null) {
            return "Tài khoản không tồn tại";
        }

        if (!PasswordUtil.verify(oldPassword, account.getPassword())) {
            return "Mật khẩu cũ không đúng";
        }

        if (oldPassword.equals(newPassword)) {
            return "Mật khẩu mới không được trùng mật khẩu cũ";
        }

        return dao.updatePassword(id, PasswordUtil.hashMD5(newPassword))
                ? null : "Lỗi hệ thống, không thể đổi mật khẩu";
    }

    // ===== GỬI OTP =====
    @Override
    public String sendOtp(String email) {
        if (!ValidationUtil.isValidEmail(email)) {
            return "Email không đúng định dạng";
        }

        Account account = dao.findByEmail(email.trim());
        if (account == null) {
            return "Email không tồn tại trong hệ thống";
        }

        if (!account.isActive()) {
            return "Tài khoản đã bị khóa, không thể đặt lại mật khẩu";
        }

        String otp = PasswordUtil.generateOTP();
        LocalDateTime expiredAt = LocalDateTime.now().plusMinutes(5);
        dao.saveOtp(account.getId(), otp, expiredAt);

        boolean sent = EmailUtil.sendOtpEmail(email.trim(), otp);
        return sent ? null : "Không thể gửi email, vui lòng thử lại";
    }

    // ===== RESET MẬT KHẨU =====
    @Override
    public String resetPassword(String email, String otp, String newPassword) {
        if (!ValidationUtil.isValidOtp(otp)) {
            return "Mã OTP không hợp lệ";
        }

        if (!ValidationUtil.isValidPassword(newPassword)) {
            return "Mật khẩu mới phải có ít nhất 6 ký tự";
        }

        Account account = dao.findByEmail(email.trim());
        if (account == null) {
            return "Email không tồn tại trong hệ thống";
        }

        if (!otp.trim().equals(account.getOtp())) {
            return "Mã OTP không đúng";
        }

        if (!account.isOtpValid()) {
            return "Mã OTP đã hết hạn, vui lòng yêu cầu mã mới";
        }

        dao.updatePassword(account.getId(), PasswordUtil.hashMD5(newPassword));
        dao.clearOtp(account.getId());

        return null;
    }
}
