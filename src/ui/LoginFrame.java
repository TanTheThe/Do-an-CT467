/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import service.AccountService;
import service.AccountServiceImpl;
import model.Account;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    private final AccountService service = new AccountServiceImpl();

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnForgotPassword;
    private JLabel lblMessage;

    public LoginFrame() {
        initComponents();
        setupFrame();
    }

    // ===== KHỞI TẠO GIAO DIỆN =====
    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- Tiêu đề ---
        JLabel lblTitle = new JLabel("ACCOUNT MANAGER", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(new Color(44, 62, 80));
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(30, 10, 20, 10);
        add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(6, 10, 6, 10);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0; gbc.gridy = 1;
        add(lblUsername, gbc);

        txtUsername = new JTextField(20);
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        txtUsername.setPreferredSize(new Dimension(220, 32));
        gbc.gridx = 1; gbc.gridy = 1;
        add(txtUsername, gbc);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0; gbc.gridy = 2;
        add(lblPassword, gbc);

        txtPassword = new JPasswordField(20);
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        txtPassword.setPreferredSize(new Dimension(220, 32));
        gbc.gridx = 1; gbc.gridy = 2;
        add(txtPassword, gbc);

        lblMessage = new JLabel("", SwingConstants.CENTER);
        lblMessage.setFont(new Font("Arial", Font.ITALIC, 12));
        lblMessage.setForeground(Color.RED);
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        add(lblMessage, gbc);

        // --- Nút Đăng nhập ---
        btnLogin = new JButton("Đăng nhập");
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogin.setBackground(new Color(52, 152, 219));
        btnLogin.setForeground(Color.BLACK);
        btnLogin.setFocusPainted(false);
        btnLogin.setPreferredSize(new Dimension(200, 36));
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(4, 40, 4, 40);
        add(btnLogin, gbc);

        // --- Nút Quên mật khẩu ---
        btnForgotPassword = new JButton("Quên mật khẩu?");
        btnForgotPassword.setFont(new Font("Arial", Font.PLAIN, 12));
        btnForgotPassword.setForeground(new Color(52, 152, 219));
        btnForgotPassword.setBorderPainted(false);
        btnForgotPassword.setContentAreaFilled(false);
        btnForgotPassword.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridx = 0; gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 10, 20, 10);
        add(btnForgotPassword, gbc);

        // ===== GẮN SỰ KIỆN =====

        // Nhấn nút Login
        btnLogin.addActionListener(e -> doLogin());

        // Nhấn Enter ở ô password cũng login
        txtPassword.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) doLogin();
            }
        });

        // Nhấn nút Quên mật khẩu
        btnForgotPassword.addActionListener(e -> {
            new ForgotPasswordFrame().setVisible(true);
        });
    }

    // ===== SETUP FRAME =====
    private void setupFrame() {
        setTitle("Đăng nhập - Account Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        pack();
        setLocationRelativeTo(null);
    }

    // ===== XỬ LÝ ĐĂNG NHẬP =====
    private void doLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        // Validate rỗng
        if (username.isEmpty() || password.isEmpty()) {
            showMessage("Vui lòng nhập đầy đủ username và mật khẩu", Color.RED);
            return;
        }

        // Gọi service
        Account account = service.login(username, password);

        if (account != null) {
            showMessage("Đăng nhập thành công!", new Color(39, 174, 96));
            dispose(); // Đóng LoginFrame
            new MainFrame(account).setVisible(true);
        } else {
            showMessage("Username hoặc mật khẩu không đúng", Color.RED);
            txtPassword.setText("");
            txtPassword.requestFocus();
        }
    }

    // ===== HIỂN THỊ THÔNG BÁO =====
    private void showMessage(String message, Color color) {
        lblMessage.setText(message);
        lblMessage.setForeground(color);
    }
}
