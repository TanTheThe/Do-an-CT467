/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;
import model.Account;
import javax.swing.*;
import java.awt.*;


public class MainFrame extends JFrame {

    private final Account currentUser;

    private JLabel lblWelcome;
    private JLabel lblRole;
    private JButton btnChangePassword;
    private JButton btnLogout;
    private AccountListPanel accountListPanel;

    public MainFrame(Account currentUser) {
        this.currentUser = currentUser;
        initComponents();
        setupFrame();
    }

    // ===== KHỞI TẠO GIAO DIỆN =====
    private void initComponents() {
        setLayout(new BorderLayout());

        // ===== PANEL PHÍA TRÊN (Header) =====
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(44, 62, 80));
        headerPanel.setPreferredSize(new Dimension(0, 60));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 16));

        // Thông tin người dùng (bên trái header)
        JPanel userInfoPanel = new JPanel(new GridLayout(2, 1));
        userInfoPanel.setOpaque(false);

        lblWelcome = new JLabel("Xin chào, " + currentUser.getFullName());
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 14));
        lblWelcome.setForeground(Color.WHITE);

        lblRole = new JLabel("Vai trò: " + (currentUser.isAdmin() ? "Quản trị viên" : "Người dùng"));
        lblRole.setFont(new Font("Arial", Font.PLAIN, 12));
        lblRole.setForeground(new Color(189, 195, 199));

        userInfoPanel.add(lblWelcome);
        userInfoPanel.add(lblRole);
        headerPanel.add(userInfoPanel, BorderLayout.WEST);

        // Nút bên phải header
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 12));
        btnPanel.setOpaque(false);

        btnChangePassword = new JButton("Đổi mật khẩu");
        btnChangePassword.setFont(new Font("Arial", Font.PLAIN, 13));
        btnChangePassword.setBackground(new Color(52, 73, 94));
        btnChangePassword.setForeground(Color.BLACK);
        btnChangePassword.setFocusPainted(false);
        btnChangePassword.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnLogout = new JButton("Đăng xuất");
        btnLogout.setFont(new Font("Arial", Font.PLAIN, 13));
        btnLogout.setBackground(new Color(231, 76, 60));
        btnLogout.setForeground(Color.BLACK);
        btnLogout.setFocusPainted(false);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnPanel.add(btnChangePassword);
        btnPanel.add(btnLogout);
        headerPanel.add(btnPanel, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // ===== PANEL GIỮA (Danh sách tài khoản) =====
        accountListPanel = new AccountListPanel(currentUser);
        add(accountListPanel, BorderLayout.CENTER);

        // ===== GẮN SỰ KIỆN =====
        // Nút Đổi mật khẩu
        btnChangePassword.addActionListener(e -> {
            ChangePasswordDialog dialog = new ChangePasswordDialog(this, currentUser);
            dialog.setVisible(true);
        });

        // Nút Đăng xuất
        btnLogout.addActionListener(e -> doLogout());
    }

    // ===== SETUP FRAME =====
    private void setupFrame() {
        setTitle("Account Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setMinimumSize(new Dimension(750, 500));
        setLocationRelativeTo(null);
    }

    // ===== XỬ LÝ ĐĂNG XUẤT =====
    private void doLogout() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn đăng xuất không?",
                "Xác nhận đăng xuất",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginFrame().setVisible(true);
        }
    }
}
