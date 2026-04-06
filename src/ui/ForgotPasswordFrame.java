/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import service.AccountService;
import service.AccountServiceImpl;

import javax.swing.*;
import java.awt.*;

public class ForgotPasswordFrame extends JFrame {

    private final AccountService service = new AccountServiceImpl();

    private JTextField txtEmail;
    private JButton btnSendOtp;
    private JButton btnBackToLogin;
    private JLabel lblMessage;

    public ForgotPasswordFrame() {
        initComponents();
        setupFrame();
    }

    // ===== KHỞI TẠO GIAO DIỆN =====
    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 12, 8, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // ===== TIÊU ĐỀ =====
        JLabel lblTitle = new JLabel("Quên mật khẩu", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(44, 62, 80));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(24, 12, 4, 12);
        add(lblTitle, gbc);

        // ===== MÔ TẢ =====
        JLabel lblDesc = new JLabel(
                "<html><div style='text-align:center; color:#7f8c8d;'>"
                + "Nhập email đã đăng ký, chúng tôi sẽ<br>gửi mã OTP về email của bạn.</div></html>",
                SwingConstants.CENTER);
        lblDesc.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 12, 16, 12);
        add(lblDesc, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(6, 12, 6, 12);

        // ===== EMAIL =====
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(lblEmail, gbc);

        txtEmail = new JTextField(22);
        txtEmail.setFont(new Font("Arial", Font.PLAIN, 13));
        txtEmail.setPreferredSize(new Dimension(240, 30));
        gbc.gridx = 1;
        gbc.gridy = 2;
        add(txtEmail, gbc);

        // ===== THÔNG BÁO =====
        lblMessage = new JLabel(" ", SwingConstants.CENTER);
        lblMessage.setFont(new Font("Arial", Font.ITALIC, 12));
        lblMessage.setForeground(Color.RED);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        add(lblMessage, gbc);

        // ===== NÚT GỬI OTP =====
        btnSendOtp = new JButton("Gửi mã OTP");
        btnSendOtp.setFont(new Font("Arial", Font.BOLD, 13));
        btnSendOtp.setBackground(new Color(52, 152, 219));
        btnSendOtp.setForeground(Color.WHITE);
        btnSendOtp.setFocusPainted(false);
        btnSendOtp.setPreferredSize(new Dimension(200, 34));
        btnSendOtp.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(4, 40, 4, 40);
        add(btnSendOtp, gbc);

        // ===== NÚT QUAY LẠI =====
        btnBackToLogin = new JButton("← Quay lại đăng nhập");
        btnBackToLogin.setFont(new Font("Arial", Font.PLAIN, 12));
        btnBackToLogin.setForeground(new Color(52, 152, 219));
        btnBackToLogin.setBorderPainted(false);
        btnBackToLogin.setContentAreaFilled(false);
        btnBackToLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 12, 20, 12);
        add(btnBackToLogin, gbc);

        // ===== GẮN SỰ KIỆN =====
        // Nhấn Enter trong ô email
        txtEmail.addActionListener(e -> doSendOtp());

        // Nút Gửi OTP
        btnSendOtp.addActionListener(e -> doSendOtp());

        // Nút Quay lại
        btnBackToLogin.addActionListener(e -> dispose());
    }

    // ===== SETUP FRAME =====
    private void setupFrame() {
        setTitle("Quên mật khẩu - Account Manager");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        pack();
        setLocationRelativeTo(null);
    }

    // ===== XỬ LÝ GỬI OTP =====
    private void doSendOtp() {
        String email = txtEmail.getText().trim();

        if (email.isEmpty()) {
            showMessage("Vui lòng nhập email", Color.RED);
            return;
        }

        // Disable nút, đổi chữ để tránh bấm nhiều lần trong lúc gửi mail
        btnSendOtp.setEnabled(false);
        btnSendOtp.setText("Đang gửi...");
        lblMessage.setText(" ");

        // Gửi mail trên thread riêng để không đơ giao diện
        SwingWorker<String, Void> worker = new SwingWorker<>() {
            @Override
            protected String doInBackground() {
                return service.sendOtp(email);
            }

            @Override
            protected void done() {
                try {
                    String error = get();
                    if (error == null) {
                        // Thành công → mở màn hình nhập OTP
                        showMessage("Đã gửi OTP! Kiểm tra hộp thư của bạn.", new Color(39, 174, 96));
                        dispose();
                        new OtpVerifyFrame(email).setVisible(true);
                    } else {
                        // Thất bại → hiện lỗi, bật lại nút
                        showMessage(error, Color.RED);
                        btnSendOtp.setEnabled(true);
                        btnSendOtp.setText("Gửi mã OTP");
                    }
                } catch (Exception ex) {
                    showMessage("Lỗi không xác định: " + ex.getMessage(), Color.RED);
                    btnSendOtp.setEnabled(true);
                    btnSendOtp.setText("Gửi mã OTP");
                }
            }
        };
        worker.execute();
    }

    // ===== HIỂN THỊ THÔNG BÁO =====
    private void showMessage(String message, Color color) {
        lblMessage.setText(message);
        lblMessage.setForeground(color);
    }
}
