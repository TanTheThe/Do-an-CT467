/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.util.regex.Pattern;

/**
 *
 * @author PC
 */
public class ValidationUtil {

    public static boolean isValidUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        return Pattern.matches("^[a-zA-Z0-9_]{4,50}$", username.trim());
    }

    public static boolean isValidPassword(String password) {
        if (password == null) {
            return false;
        }
        return password.length() >= 6;
    }

    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return Pattern.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$", email.trim());
    }

    public static boolean isValidFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            return false;
        }
        return fullName.trim().length() <= 100;
    }

    public static boolean isValidOtp(String otp) {
        if (otp == null) {
            return false;
        }
        return Pattern.matches("^[0-9]{6}$", otp.trim());
    }

    public static String validateNewAccount(String username, String password, String email, String fullName) {
        if (!isValidUsername(username)) {
            return "Username phải từ 4-50 ký tự, chỉ gồm chữ, số và dấu gạch dưới (_)";
        }
        if (!isValidPassword(password)) {
            return "Mật khẩu phải có ít nhất 6 ký tự";
        }
        if (!isValidEmail(email)) {
            return "Email không đúng định dạng";
        }
        if (!isValidFullName(fullName)) {
            return "Họ tên không được để trống và tối đa 100 ký tự";
        }
        return null;
    }
}
