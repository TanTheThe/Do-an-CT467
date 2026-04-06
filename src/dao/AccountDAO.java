/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import model.Account;
import java.util.List;

/**
 *
 * @author PC
 */
public interface AccountDAO {

    Account findByUsernameAndPassword(String username, String password);

    Account findById(int id);

    Account findByUsername(String username);

    Account findByEmail(String email);

    List<Account> findAll();

    List<Account> searchByKeyword(String keyword);

    boolean insert(Account account);

    boolean update(Account account);

    boolean delete(int id);

    boolean setActive(int id, boolean isActive);

    boolean saveOtp(int id, String otp, java.time.LocalDateTime expiredAt);

    boolean clearOtp(int id);

    boolean updatePassword(int id, String newHashedPassword);
}
