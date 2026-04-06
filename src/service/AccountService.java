/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package service;

import model.Account;
import java.util.List;

/**
 *
 * @author PC
 */
public interface AccountService {

    Account login(String username, String password);

    Account findById(int id);

    Account findByUsername(String username);

    Account findByEmail(String email);

    List<Account> findAll();

    List<Account> searchByKeyword(String keyword);

    String addAccount(String username, String password, String email, String fullName, String role);

    String updateAccount(int id, String email, String fullName, String role);

    String deleteAccount(int id, Account currentUser);

    boolean setActive(int id, boolean isActive);

    String changePassword(int id, String oldPassword, String newPassword);

    String sendOtp(String email);

    String resetPassword(String email, String otp, String newPassword);
}
