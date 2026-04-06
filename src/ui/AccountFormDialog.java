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

public class AccountFormDialog extends JDialog {

    private final Account editTarget;   // null = thêm mới, có giá trị = chỉnh sửa
    private final Account currentUser;
    private final AccountService service = new AccountServiceImpl();

    // ===== COMPONENTS =====
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JTextField txtEmail;
    private JTextField txtFullName;
    private JComboBox<String> cmbRole;
    private JButton btnSave;
    private JButton btnCancel;
    private JLabel lblMessage;

    public AccountFormDialog(JFrame parent, Account editTarget, Account currentUser) {
        super(parent, true); // modal = true, chặn thao tác màn hình sau
        this.editTarget  = editTarget;
        this.currentUser = currentUser;
        initComponents();
        setupDialog();

        // Nếu đang sửa thì điền dữ liệu vào form
        if (editTarget != null) fillForm();
    }

    // ===== KHỞI TẠO GIAO DIỆN =====
    private void initComponents() {
        boolean isEdit = (editTarget != null);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets  = new Insets(8, 12, 8, 12);
        gbc.fill    = GridBagConstraints.HORIZONTAL;
        gbc.anchor  = GridBagConstraints.WEST;

        // ===== TIÊU ĐỀ =====
        JLabel lblTitle = new JLabel(isEdit ? "Chỉnh sửa tài khoản" : "Thêm tài khoản mới");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitle.setForeground(new Color(44, 62, 80));
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(16, 12, 12, 12);
        add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.insets    = new Insets(6, 12, 6, 12);

        // ===== USERNAME =====
        addLabel("Username: *", 0, 1, gbc);
        txtUsername = new JTextField(22);
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 13));
        txtUsername.setPreferredSize(new Dimension(240, 30));
        if (isEdit) {
            // Không cho đổi username khi sửa
            txtUsername.setEditable(false);
            txtUsername.setBackground(new Color(236, 240, 241));
        }
        addComponent(txtUsername, 1, 1, gbc);

        // ===== PASSWORD (chỉ hiện khi thêm mới) =====
        if (!isEdit) {
            addLabel("Mật khẩu: *", 0, 2, gbc);
            txtPassword = new JPasswordField(22);
            txtPassword.setFont(new Font("Arial", Font.PLAIN, 13));
            txtPassword.setPreferredSize(new Dimension(240, 30));
            addComponent(txtPassword, 1, 2, gbc);
        }

        // ===== EMAIL =====
        int emailRow = isEdit ? 2 : 3;
        addLabel("Email: *", 0, emailRow, gbc);
        txtEmail = new JTextField(22);
        txtEmail.setFont(new Font("Arial", Font.PLAIN, 13));
        txtEmail.setPreferredSize(new Dimension(240, 30));
        addComponent(txtEmail, 1, emailRow, gbc);

        // ===== HỌ TÊN =====
        int nameRow = emailRow + 1;
        addLabel("Họ tên: *", 0, nameRow, gbc);
        txtFullName = new JTextField(22);
        txtFullName.setFont(new Font("Arial", Font.PLAIN, 13));
        txtFullName.setPreferredSize(new Dimension(240, 30));
        addComponent(txtFullName, 1, nameRow, gbc);

        // ===== VAI TRÒ =====
        int roleRow = nameRow + 1;
        addLabel("Vai trò: *", 0, roleRow, gbc);
        cmbRole = new JComboBox<>(new String[]{"USER", "ADMIN"});
        cmbRole.setFont(new Font("Arial", Font.PLAIN, 13));
        cmbRole.setPreferredSize(new Dimension(240, 30));

        // USER thường không được tự đổi role
        if (!currentUser.isAdmin()) {
            cmbRole.setEnabled(false);
        }
        addComponent(cmbRole, 1, roleRow, gbc);

        // ===== THÔNG BÁO LỖI =====
        int msgRow = roleRow + 1;
        lblMessage = new JLabel(" ");
        lblMessage.setFont(new Font("Arial", Font.ITALIC, 12));
        lblMessage.setForeground(Color.RED);
        gbc.gridx     = 0; gbc.gridy = msgRow;
        gbc.gridwidth = 2;
        add(lblMessage, gbc);

        // ===== NÚT SAVE & CANCEL =====
        int btnRow = msgRow + 1;
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));

        btnSave = new JButton(isEdit ? "Lưu thay đổi" : "Thêm tài khoản");
        btnSave.setFont(new Font("Arial", Font.BOLD, 13));
        btnSave.setBackground(new Color(39, 174, 96));
        btnSave.setForeground(Color.BLACK);
        btnSave.setFocusPainted(false);
        btnSave.setPreferredSize(new Dimension(140, 34));
        btnSave.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnCancel = new JButton("Hủy");
        btnCancel.setFont(new Font("Arial", Font.PLAIN, 13));
        btnCancel.setPreferredSize(new Dimension(80, 34));
        btnCancel.setFocusPainted(false);
        btnCancel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnPanel.add(btnSave);
        btnPanel.add(btnCancel);

        gbc.gridx     = 0; gbc.gridy = btnRow;
        gbc.gridwidth = 2;
        gbc.insets    = new Insets(4, 12, 16, 12);
        add(btnPanel, gbc);

        // ===== GẮN SỰ KIỆN =====
        btnSave.addActionListener(e -> doSave());
        btnCancel.addActionListener(e -> dispose());
    }

    // ===== SETUP DIALOG =====
    private void setupDialog() {
        boolean isEdit = (editTarget != null);
        setTitle(isEdit ? "Chỉnh sửa tài khoản" : "Thêm tài khoản mới");
        setResizable(false);
        pack();
        setLocationRelativeTo(getParent());
    }

    // ===== ĐIỀN DỮ LIỆU VÀO FORM KHI SỬA =====
    private void fillForm() {
        txtUsername.setText(editTarget.getUsername());
        txtEmail.setText(editTarget.getEmail());
        txtFullName.setText(editTarget.getFullName());
        cmbRole.setSelectedItem(editTarget.getRole());
    }

    // ===== XỬ LÝ LƯU =====
    private void doSave() {
        boolean isEdit = (editTarget != null);
        String error;

        if (isEdit) {
            // Chỉnh sửa
            error = service.updateAccount(
                editTarget.getId(),
                txtEmail.getText().trim(),
                txtFullName.getText().trim(),
                (String) cmbRole.getSelectedItem()
            );
        } else {
            // Thêm mới
            error = service.addAccount(
                txtUsername.getText().trim(),
                new String(txtPassword.getPassword()),
                txtEmail.getText().trim(),
                txtFullName.getText().trim(),
                (String) cmbRole.getSelectedItem()
            );
        }

        if (error == null) {
            // Thành công
            JOptionPane.showMessageDialog(this,
                isEdit ? "Cập nhật tài khoản thành công!" : "Thêm tài khoản thành công!",
                "Thành công",
                JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            // Thất bại → hiện lỗi ngay trên form
            lblMessage.setText(error);
        }
    }

    // ===== HELPER: thêm label vào grid =====
    private void addLabel(String text, int x, int y, GridBagConstraints gbc) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = x; gbc.gridy = y;
        gbc.gridwidth = 1;
        add(lbl, gbc);
    }

    // ===== HELPER: thêm component vào grid =====
    private void addComponent(JComponent comp, int x, int y, GridBagConstraints gbc) {
        gbc.gridx = x; gbc.gridy = y;
        gbc.gridwidth = 1;
        add(comp, gbc);
    }
}
