/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import service.AccountService;
import service.AccountServiceImpl;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class OtpVerifyFrame extends JFrame {

    private final String email;
    private final AccountService service = new AccountServiceImpl();

    // ===== COMPONENTS =====
    private JTextField txtOtp;
    private JPasswordField txtNewPassword;
    private JPasswordField txtConfirmPassword;
    private JCheckBox chkShowPassword;
    private JButton btnConfirm;
    private JButton btnResendOtp;
    private JLabel lblMessage;
    private JLabel lblCountdown;
    private Timer countdownTimer;
    private int secondsLeft = 300; // 5 phút

    public OtpVerifyFrame(String email) {
        this.email = email;
        initComponents();
        setupFrame();
        startCountdown();
    }

    // ===== KHỞI TẠO GIAO DIỆN =====
    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 12, 8, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // ===== TIÊU ĐỀ =====
        JLabel lblTitle = new JLabel("Xác nhận OTP", SwingConstants.CENTER);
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
                + "Mã OTP đã được gửi tới:<br><b>" + email + "</b></div></html>",
                SwingConstants.CENTER);
        lblDesc.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 12, 8, 12);
        add(lblDesc, gbc);

        // ===== ĐẾM NGƯỢC =====
        lblCountdown = new JLabel("Mã hết hạn sau: 05:00", SwingConstants.CENTER);
        lblCountdown.setFont(new Font("Arial", Font.BOLD, 13));
        lblCountdown.setForeground(new Color(231, 76, 60));
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 12, 12, 12);
        add(lblCountdown, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(6, 12, 6, 12);

        // ===== MÃ OTP =====
        addLabel("Mã OTP: *", 0, 3, gbc);
        txtOtp = new JTextField(10);
        txtOtp.setFont(new Font("Arial", Font.BOLD, 18));
        txtOtp.setHorizontalAlignment(JTextField.CENTER);
        txtOtp.setPreferredSize(new Dimension(240, 36));
        // Chỉ cho nhập số, tối đa 6 ký tự
        txtOtp.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (!Character.isDigit(e.getKeyChar()) || txtOtp.getText().length() >= 6) {
                    e.consume();
                }
            }
        });
        addComponent(txtOtp, 1, 3, gbc);

        // ===== MẬT KHẨU MỚI =====
        addLabel("Mật khẩu mới: *", 0, 4, gbc);
        txtNewPassword = new JPasswordField(22);
        txtNewPassword.setFont(new Font("Arial", Font.PLAIN, 13));
        txtNewPassword.setPreferredSize(new Dimension(240, 30));
        addComponent(txtNewPassword, 1, 4, gbc);

        // ===== XÁC NHẬN MẬT KHẨU =====
        addLabel("Xác nhận mật khẩu: *", 0, 5, gbc);
        txtConfirmPassword = new JPasswordField(22);
        txtConfirmPassword.setFont(new Font("Arial", Font.PLAIN, 13));
        txtConfirmPassword.setPreferredSize(new Dimension(240, 30));
        addComponent(txtConfirmPassword, 1, 5, gbc);

        // ===== CHECKBOX HIỆN MẬT KHẨU =====
        chkShowPassword = new JCheckBox("Hiện mật khẩu");
        chkShowPassword.setFont(new Font("Arial", Font.PLAIN, 12));
        chkShowPassword.setFocusPainted(false);
        gbc.gridx = 1;
        gbc.gridy = 6;
        add(chkShowPassword, gbc);

        // ===== THÔNG BÁO =====
        lblMessage = new JLabel(" ", SwingConstants.CENTER);
        lblMessage.setFont(new Font("Arial", Font.ITALIC, 12));
        lblMessage.setForeground(Color.RED);
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        add(lblMessage, gbc);

        // ===== NÚT XÁC NHẬN =====
        btnConfirm = new JButton("Xác nhận đặt lại mật khẩu");
        btnConfirm.setFont(new Font("Arial", Font.BOLD, 13));
        btnConfirm.setBackground(new Color(39, 174, 96));
        btnConfirm.setForeground(Color.WHITE);
        btnConfirm.setFocusPainted(false);
        btnConfirm.setPreferredSize(new Dimension(240, 34));
        btnConfirm.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(4, 40, 4, 40);
        add(btnConfirm, gbc);

        // ===== NÚT GỬI LẠI OTP =====
        btnResendOtp = new JButton("Gửi lại mã OTP");
        btnResendOtp.setFont(new Font("Arial", Font.PLAIN, 12));
        btnResendOtp.setForeground(new Color(52, 152, 219));
        btnResendOtp.setBorderPainted(false);
        btnResendOtp.setContentAreaFilled(false);
        btnResendOtp.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 12, 20, 12);
        add(btnResendOtp, gbc);

        // ===== GẮN SỰ KIỆN =====
        // Nút Xác nhận
        btnConfirm.addActionListener(e -> doConfirm());

        // Nhấn Enter ở ô xác nhận mật khẩu
        txtConfirmPassword.addActionListener(e -> doConfirm());

        // Checkbox hiện/ẩn mật khẩu
        chkShowPassword.addActionListener(e -> {
            char echo = chkShowPassword.isSelected() ? '\0' : '•';
            txtNewPassword.setEchoChar(echo);
            txtConfirmPassword.setEchoChar(echo);
        });

        // Nút Gửi lại OTP
        btnResendOtp.addActionListener(e -> doResendOtp());
    }

    // ===== SETUP FRAME =====
    private void setupFrame() {
        setTitle("Xác nhận OTP - Account Manager");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        pack();
        setLocationRelativeTo(null);
    }

    // ===== ĐẾM NGƯỢC 5 PHÚT =====
    private void startCountdown() {
        secondsLeft = 300;
        countdownTimer = new Timer(1000, e -> {
            secondsLeft--;
            int minutes = secondsLeft / 60;
            int seconds = secondsLeft % 60;
            lblCountdown.setText(String.format("Mã hết hạn sau: %02d:%02d", minutes, seconds));

            if (secondsLeft <= 60) {
                // Đổi sang màu đỏ đậm khi còn 1 phút
                lblCountdown.setForeground(new Color(192, 57, 43));
            }

            if (secondsLeft <= 0) {
                countdownTimer.stop();
                lblCountdown.setText("Mã OTP đã hết hạn");
                lblCountdown.setForeground(Color.GRAY);
                btnConfirm.setEnabled(false);
                showMessage("Mã OTP đã hết hạn, vui lòng gửi lại", Color.RED);
            }
        });
        countdownTimer.start();
    }

    // ===== XỬ LÝ XÁC NHẬN OTP & ĐẶT LẠI MẬT KHẨU =====
    private void doConfirm() {
        String otp = txtOtp.getText().trim();
        String newPassword = new String(txtNewPassword.getPassword());
        String confirmPassword = new String(txtConfirmPassword.getPassword());

        // Validate rỗng
        if (otp.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            showMessage("Vui lòng nhập đầy đủ tất cả các trường", Color.RED);
            return;
        }

        // Kiểm tra OTP đủ 6 số chưa
        if (otp.length() != 6) {
            showMessage("Mã OTP phải đủ 6 chữ số", Color.RED);
            return;
        }

        // Kiểm tra mật khẩu mới và xác nhận có khớp không
        if (!newPassword.equals(confirmPassword)) {
            showMessage("Mật khẩu mới và xác nhận không khớp", Color.RED);
            txtConfirmPassword.setText("");
            txtConfirmPassword.requestFocus();
            return;
        }

        // Gọi service reset mật khẩu
        String error = service.resetPassword(email, otp, newPassword);

        if (error == null) {
            // Thành công
            countdownTimer.stop();
            JOptionPane.showMessageDialog(this,
                    "Đặt lại mật khẩu thành công!\nVui lòng đăng nhập lại.",
                    "Thành công",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new LoginFrame().setVisible(true);
        } else {
            showMessage(error, Color.RED);
            if (error.contains("OTP")) {
                txtOtp.setText("");
                txtOtp.requestFocus();
            }
        }
    }

    // ===== GỬI LẠI OTP =====
    private void doResendOtp() {
        btnResendOtp.setEnabled(false);
        btnResendOtp.setText("Đang gửi...");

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
                        showMessage("Đã gửi lại OTP! Kiểm tra hộp thư.", new Color(39, 174, 96));
                        // Reset đếm ngược
                        countdownTimer.stop();
                        btnConfirm.setEnabled(true);
                        txtOtp.setText("");
                        startCountdown();
                    } else {
                        showMessage(error, Color.RED);
                    }
                } catch (Exception ex) {
                    showMessage("Lỗi không xác định", Color.RED);
                } finally {
                    btnResendOtp.setEnabled(true);
                    btnResendOtp.setText("Gửi lại mã OTP");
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

    // ===== HELPER: thêm label =====
    private void addLabel(String text, int x, int y, GridBagConstraints gbc) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = 1;
        add(lbl, gbc);
    }

    // ===== HELPER: thêm component =====
    private void addComponent(JComponent comp, int x, int y, GridBagConstraints gbc) {
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = 1;
        add(comp, gbc);
    }

    // ===== DỪNG TIMER KHI ĐÓNG CỬA SỔ =====
    @Override
    public void dispose() {
        if (countdownTimer != null) {
            countdownTimer.stop();
        }
        super.dispose();
    }
}
