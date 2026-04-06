/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.time.LocalDateTime;
/**
 *
 * @author PC
 */
public class Account {
    private int id;
    private String username;
    private String password;
    private String email;
    private String fullName;
    private String role;          
    private boolean isActive;
    private String otp;
    private LocalDateTime otpExpiredAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public Account() {}
    
    public Account(String username, String password, String email, String fullName, String role) {
        this.username = username;
        this.password = password;
        this.email    = email;
        this.fullName = fullName;
        this.role     = role;
        this.isActive = true;
    }
    
    public int getId() { 
        return id; 
    }
    public void setId(int id) { 
        this.id = id; 
    }

    public String getUsername() { 
        return username; 
    }
    public void setUsername(String username) { 
        this.username = username; 
    }

    public String getPassword() { 
        return password; 
    }
    public void setPassword(String password) { 
        this.password = password; 
    }

    public String getEmail() { 
        return email; 
    }
    public void setEmail(String email) { 
        this.email = email; 
    }

    public String getFullName() { 
        return fullName; 
    }
    public void setFullName(String fullName) { 
        this.fullName = fullName; 
    }

    public String getRole() { 
        return role; 
    }
    public void setRole(String role) { 
        this.role = role; 
    }

    public boolean isActive() { 
        return isActive; 
    }
    public void setActive(boolean active) { 
        this.isActive = active; 
    }

    public String getOtp() { 
        return otp; 
    }
    public void setOtp(String otp) { 
        this.otp = otp; 
    }

    public LocalDateTime getOtpExpiredAt() { 
        return otpExpiredAt; 
    }
    public void setOtpExpiredAt(LocalDateTime otpExpiredAt) { 
        this.otpExpiredAt = otpExpiredAt; 
    }

    public LocalDateTime getCreatedAt() { 
        return createdAt; 
    }
    public void setCreatedAt(LocalDateTime createdAt) { 
        this.createdAt = createdAt; 
    }

    public LocalDateTime getUpdatedAt() { 
        return updatedAt; 
    }
    public void setUpdatedAt(LocalDateTime updatedAt) { 
        this.updatedAt = updatedAt; 
    }
    
    public boolean isAdmin() {
        return "ADMIN".equals(this.role);
    }
    
    public boolean isOtpValid() {
        if (this.otp == null || this.otpExpiredAt == null) return false;
        return LocalDateTime.now().isBefore(this.otpExpiredAt);
    }
    
    @Override
    public String toString() {
        return "Account{"
                + "id=" + id
                + ", username='" + username + "'"
                + ", email='" + email + "'"
                + ", fullName='" + fullName + "'"
                + ", role='" + role + "'"
                + ", isActive=" + isActive
                + "}";
    }
}
