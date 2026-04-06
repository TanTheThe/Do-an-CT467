/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import model.Account;
import service.AccountService;
import service.AccountServiceImpl;

import javax.swing.*;
import java.awt.*;

public class ChangePasswordDialog extends JDialog {

    private final Account currentUser;
    private final AccountService service = new AccountServiceImpl();

    // ===== COMPONENTS =====
    private JPasswordField txtOldPassword;
    private JPasswordField txtNewPassword;
    private JPasswordField txtConfirmPassword;
    private JCheckBox chkShowPassword;
    private JButton btnSave;
    private JButton btnCancel;
    private JLabel lblMessage;

    public ChangePasswordDialog(JFrame parent, Account currentUser) {
        super(parent, true);
        this.currentUser = currentUser;
        initComponents();
        setupDialog();
    }

    // ===== KHỞI TẠO GIAO DIỆN =====
    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 12, 8, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // ===== TIÊU ĐỀ =====
        JLabel lblTitle = new JLabel("Đổi mật khẩu");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitle.setForeground(new Color(44, 62, 80));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(16, 12, 12, 12);
        add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(6, 12, 6, 12);

        // ===== MẬT KHẨU CŨ =====
        addLabel("Mật khẩu cũ: *", 0, 1, gbc);
        txtOldPassword = new JPasswordField(22);
        txtOldPassword.setFont(new Font("Arial", Font.PLAIN, 13));
        txtOldPassword.setPreferredSize(new Dimension(240, 30));
        addComponent(txtOldPassword, 1, 1, gbc);

        // ===== MẬT KHẨU MỚI =====
        addLabel("Mật khẩu mới: *", 0, 2, gbc);
        txtNewPassword = new JPasswordField(22);
        txtNewPassword.setFont(new Font("Arial", Font.PLAIN, 13));
        txtNewPassword.setPreferredSize(new Dimension(240, 30));
        addComponent(txtNewPassword, 1, 2, gbc);

        // ===== XÁC NHẬN MẬT KHẨU MỚI =====
        addLabel("Xác nhận mật khẩu: *", 0, 3, gbc);
        txtConfirmPassword = new JPasswordField(22);
        txtConfirmPassword.setFont(new Font("Arial", Font.PLAIN, 13));
        txtConfirmPassword.setPreferredSize(new Dimension(240, 30));
        addComponent(txtConfirmPassword, 1, 3, gbc);

        // ===== CHECKBOX HIỆN MẬT KHẨU =====
        chkShowPassword = new JCheckBox("Hiện mật khẩu");
        chkShowPassword.setFont(new Font("Arial", Font.PLAIN, 12));
        chkShowPassword.setFocusPainted(false);
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        add(chkShowPassword, gbc);

        // ===== THÔNG BÁO LỖI / THÀNH CÔNG =====
        lblMessage = new JLabel(" ");
        lblMessage.setFont(new Font("Arial", Font.ITALIC, 12));
        lblMessage.setForeground(Color.RED);
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        add(lblMessage, gbc);

        // ===== NÚT LƯU & HỦY =====
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));

        btnSave = new JButton("Đổi mật khẩu");
        btnSave.setFont(new Font("Arial", Font.BOLD, 13));
        btnSave.setBackground(new Color(52, 152, 219));
        btnSave.setForeground(Color.BLACK);
        btnSave.setFocusPainted(false);
        btnSave.setPreferredSize(new Dimension(130, 34));
        btnSave.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnCancel = new JButton("Hủy");
        btnCancel.setFont(new Font("Arial", Font.PLAIN, 13));
        btnCancel.setPreferredSize(new Dimension(80, 34));
        btnCancel.setFocusPainted(false);
        btnCancel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnPanel.add(btnSave);
        btnPanel.add(btnCancel);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(4, 12, 16, 12);
        add(btnPanel, gbc);

        // ===== GẮN SỰ KIỆN =====
        // Nút Lưu
        btnSave.addActionListener(e -> doSave());

        // Nút Hủy
        btnCancel.addActionListener(e -> dispose());

        // Checkbox hiện/ẩn mật khẩu
        chkShowPassword.addActionListener(e -> {
            char echo = chkShowPassword.isSelected() ? '\0' : '•';
            txtOldPassword.setEchoChar(echo);
            txtNewPassword.setEchoChar(echo);
            txtConfirmPassword.setEchoChar(echo);
        });

        // Nhấn Enter ở ô cuối cũng lưu
        txtConfirmPassword.addActionListener(e -> doSave());
    }

    // ===== SETUP DIALOG =====
    private void setupDialog() {
        setTitle("Đổi mật khẩu - " + currentUser.getUsername());
        setResizable(false);
        pack();
        setLocationRelativeTo(getParent());
    }

    // ===== XỬ LÝ ĐỔI MẬT KHẨU =====
    private void doSave() {
        String oldPassword = new String(txtOldPassword.getPassword());
        String newPassword = new String(txtNewPassword.getPassword());
        String confirmPassword = new String(txtConfirmPassword.getPassword());

        // Validate rỗng
        if (oldPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            showMessage("Vui lòng nhập đầy đủ tất cả các trường", Color.RED);
            return;
        }

        // Kiểm tra mật khẩu mới và xác nhận có khớp không
        if (!newPassword.equals(confirmPassword)) {
            showMessage("Mật khẩu mới và xác nhận không khớp", Color.RED);
            txtConfirmPassword.setText("");
            txtConfirmPassword.requestFocus();
            return;
        }

        // Gọi service xử lý
        String error = service.changePassword(currentUser.getId(), oldPassword, newPassword);

        if (error == null) {
            // Thành công
            showMessage("Đổi mật khẩu thành công!", new Color(39, 174, 96));
            btnSave.setEnabled(false);

            // Tự đóng dialog sau 1.5 giây
            Timer timer = new Timer(1500, e -> dispose());
            timer.setRepeats(false);
            timer.start();
        } else {
            // Thất bại
            showMessage(error, Color.RED);
            if (error.contains("cũ")) {
                // Nếu lỗi do sai mật khẩu cũ thì xóa ô đó
                txtOldPassword.setText("");
                txtOldPassword.requestFocus();
            }
        }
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
}
