package ui;

import model.Account;
import service.AccountService;
import service.AccountServiceImpl;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

public class AccountListPanel extends JPanel {

    private final Account currentUser;
    private final AccountService service = new AccountServiceImpl();

    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtSearch;
    private JButton btnSearch;
    private JButton btnRefresh;
    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnToggleActive;
    private JLabel lblStatus;

    // Tên cột trong bảng
    private static final String[] COLUMNS = {
        "ID", "Username", "Họ tên", "Email", "Vai trò", "Trạng thái", "Ngày tạo"
    };

    public AccountListPanel(Account currentUser) {
        this.currentUser = currentUser;
        initComponents();
        loadData();
    }

    // ===== KHỞI TẠO GIAO DIỆN =====
    private void initComponents() {
        setLayout(new BorderLayout(0, 0));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // ===== PANEL PHÍA TRÊN (Tìm kiếm + nút) =====
        JPanel topPanel = new JPanel(new BorderLayout(8, 0));
        topPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        // Thanh tìm kiếm
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));

        JLabel lblSearch = new JLabel("Tìm kiếm:");
        lblSearch.setFont(new Font("Arial", Font.PLAIN, 13));

        txtSearch = new JTextField(22);
        txtSearch.setFont(new Font("Arial", Font.PLAIN, 13));
        txtSearch.setPreferredSize(new Dimension(220, 30));

        btnSearch = new JButton("Tìm");
        btnSearch.setFont(new Font("Arial", Font.PLAIN, 13));
        btnSearch.setBackground(new Color(52, 152, 219));
        btnSearch.setForeground(Color.BLACK);
        btnSearch.setFocusPainted(false);
        btnSearch.setPreferredSize(new Dimension(70, 30));
        btnSearch.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnRefresh = new JButton("Làm mới");
        btnRefresh.setFont(new Font("Arial", Font.PLAIN, 13));
        btnRefresh.setFocusPainted(false);
        btnRefresh.setPreferredSize(new Dimension(85, 30));
        btnRefresh.setCursor(new Cursor(Cursor.HAND_CURSOR));

        searchPanel.add(lblSearch);
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnRefresh);
        topPanel.add(searchPanel, BorderLayout.WEST);

        // Nút hành động (chỉ ADMIN mới thấy đầy đủ)
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));

        btnAdd = new JButton("+ Thêm");
        btnAdd.setFont(new Font("Arial", Font.BOLD, 13));
        btnAdd.setBackground(new Color(39, 174, 96));
        btnAdd.setForeground(Color.BLACK);
        btnAdd.setFocusPainted(false);
        btnAdd.setPreferredSize(new Dimension(90, 30));
        btnAdd.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnEdit = new JButton("✎ Sửa");
        btnEdit.setFont(new Font("Arial", Font.PLAIN, 13));
        btnEdit.setBackground(new Color(243, 156, 18));
        btnEdit.setForeground(Color.BLACK);
        btnEdit.setFocusPainted(false);
        btnEdit.setPreferredSize(new Dimension(90, 30));
        btnEdit.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnDelete = new JButton("✕ Xóa");
        btnDelete.setFont(new Font("Arial", Font.PLAIN, 13));
        btnDelete.setBackground(new Color(231, 76, 60));
        btnDelete.setForeground(Color.BLACK);
        btnDelete.setFocusPainted(false);
        btnDelete.setPreferredSize(new Dimension(90, 30));
        btnDelete.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnToggleActive = new JButton("⊘ Khóa");
        btnToggleActive.setFont(new Font("Arial", Font.PLAIN, 13));
        btnToggleActive.setBackground(new Color(149, 165, 166));
        btnToggleActive.setForeground(Color.BLACK);
        btnToggleActive.setFocusPainted(false);
        btnToggleActive.setPreferredSize(new Dimension(90, 30));
        btnToggleActive.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Chỉ ADMIN mới thấy nút Thêm / Xóa / Khóa
        if (currentUser.isAdmin()) {
            actionPanel.add(btnAdd);
            actionPanel.add(btnEdit);
            actionPanel.add(btnDelete);
            actionPanel.add(btnToggleActive);
        } else {
            // USER chỉ thấy nút Sửa (sửa thông tin của chính mình)
            actionPanel.add(btnEdit);
        }

        topPanel.add(actionPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // ===== BẢNG DỮ LIỆU =====
        tableModel = new DefaultTableModel(COLUMNS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Không cho sửa trực tiếp trên bảng
            }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(28);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(44, 62, 80));
        table.getTableHeader().setForeground(Color.BLACK);
        table.setGridColor(new Color(220, 220, 220));
        table.setSelectionBackground(new Color(174, 214, 241));

        // Căn giữa các cột ID, Vai trò, Trạng thái, Ngày tạo
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer); // ID
        table.getColumnModel().getColumn(4).setCellRenderer(centerRenderer); // Vai trò
        table.getColumnModel().getColumn(5).setCellRenderer(centerRenderer); // Trạng thái
        table.getColumnModel().getColumn(6).setCellRenderer(centerRenderer); // Ngày tạo

        // Độ rộng các cột
        table.getColumnModel().getColumn(0).setPreferredWidth(40);  // ID
        table.getColumnModel().getColumn(1).setPreferredWidth(110); // Username
        table.getColumnModel().getColumn(2).setPreferredWidth(160); // Họ tên
        table.getColumnModel().getColumn(3).setPreferredWidth(200); // Email
        table.getColumnModel().getColumn(4).setPreferredWidth(90);  // Vai trò
        table.getColumnModel().getColumn(5).setPreferredWidth(90);  // Trạng thái
        table.getColumnModel().getColumn(6).setPreferredWidth(130); // Ngày tạo

        // Tô màu dòng theo trạng thái active/inactive
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(
                        t, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    String status = (String) t.getValueAt(row, 5);
                    if ("Bị khóa".equals(status)) {
                        c.setBackground(new Color(253, 237, 236));
                        c.setForeground(new Color(169, 50, 38));
                    } else {
                        c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 248, 250));
                        c.setForeground(Color.BLACK);
                    }
                }
                if (column == 0 || column == 4 || column == 5 || column == 6) {
                    setHorizontalAlignment(SwingConstants.CENTER);
                } else {
                    setHorizontalAlignment(SwingConstants.LEFT);
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        add(scrollPane, BorderLayout.CENTER);

        // ===== PANEL PHÍA DƯỚI (Status bar) =====
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(6, 0, 0, 0));

        lblStatus = new JLabel("Đang tải dữ liệu...");
        lblStatus.setFont(new Font("Arial", Font.ITALIC, 12));
        lblStatus.setForeground(new Color(127, 140, 141));
        bottomPanel.add(lblStatus);
        add(bottomPanel, BorderLayout.SOUTH);

        // ===== GẮN SỰ KIỆN =====
        // Tìm kiếm
        btnSearch.addActionListener(e -> doSearch());

        // Nhấn Enter trong ô tìm kiếm
        txtSearch.addActionListener(e -> doSearch());

        // Làm mới
        btnRefresh.addActionListener(e -> {
            txtSearch.setText("");
            loadData();
        });

        // Thêm tài khoản
        btnAdd.addActionListener(e -> {
            AccountFormDialog dialog = new AccountFormDialog(
                    (JFrame) SwingUtilities.getWindowAncestor(this), null, currentUser);
            dialog.setVisible(true);
            loadData(); // Tải lại sau khi thêm
        });

        // Sửa tài khoản
        btnEdit.addActionListener(e -> doEdit());

        // Xóa tài khoản
        btnDelete.addActionListener(e -> doDelete());

        // Khóa / Mở khóa
        btnToggleActive.addActionListener(e -> doToggleActive());

        // Double click vào dòng để sửa
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    doEdit();
                }
            }
        });

        // Khi chọn dòng → cập nhật nút Khóa/Mở khóa
        table.getSelectionModel().addListSelectionListener(e -> updateToggleButton());
    }

    // ===== TẢI DỮ LIỆU LÊN BẢNG =====
    public void loadData() {
        List<Account> list;
        if (currentUser.isAdmin()) {
            list = service.findAll();
        } else {
            // USER chỉ thấy tài khoản của chính mình
            list = List.of(service.findById(currentUser.getId()));
        }
        populateTable(list);
    }

    // ===== ĐỔ DỮ LIỆU VÀO BẢNG =====
    private void populateTable(List<Account> list) {
        tableModel.setRowCount(0); // Xóa hết dòng cũ
        for (Account acc : list) {
            String createdAt = acc.getCreatedAt() != null
                    ? acc.getCreatedAt().toLocalDate().toString() : "";
            tableModel.addRow(new Object[]{
                acc.getId(),
                acc.getUsername(),
                acc.getFullName(),
                acc.getEmail(),
                acc.getRole(),
                acc.isActive() ? "Hoạt động" : "Bị khóa",
                createdAt
            });
        }
        lblStatus.setText("Tổng: " + list.size() + " tài khoản");
    }

    // ===== TÌM KIẾM =====
    private void doSearch() {
        String keyword = txtSearch.getText().trim();
        List<Account> list = service.searchByKeyword(keyword);
        populateTable(list);
    }

    // ===== LẤY ID TỪ DÒNG ĐANG CHỌN =====
    private int getSelectedId() {
        int row = table.getSelectedRow();
        if (row == -1) {
            return -1;
        }
        return (int) tableModel.getValueAt(row, 0);
    }

    // ===== SỬA TÀI KHOẢN =====
    private void doEdit() {
        int id = getSelectedId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn tài khoản cần sửa",
                    "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // USER chỉ được sửa tài khoản của chính mình
        if (!currentUser.isAdmin() && id != currentUser.getId()) {
            JOptionPane.showMessageDialog(this,
                    "Bạn chỉ có thể chỉnh sửa tài khoản của chính mình",
                    "Không có quyền", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Account target = service.findById(id);
        AccountFormDialog dialog = new AccountFormDialog(
                (JFrame) SwingUtilities.getWindowAncestor(this), target, currentUser);
        dialog.setVisible(true);
        loadData();
    }

    // ===== XÓA TÀI KHOẢN =====
    private void doDelete() {
        int id = getSelectedId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn tài khoản cần xóa",
                    "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String username = (String) tableModel.getValueAt(table.getSelectedRow(), 1);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa tài khoản \"" + username + "\" không?\nHành động này không thể hoàn tác!",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            String error = service.deleteAccount(id, currentUser);
            if (error == null) {
                JOptionPane.showMessageDialog(this,
                        "Xóa tài khoản thành công!",
                        "Thành công", JOptionPane.INFORMATION_MESSAGE);
                loadData();
            } else {
                JOptionPane.showMessageDialog(this,
                        error, "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ===== KHÓA / MỞ KHÓA =====
    private void doToggleActive() {
        int id = getSelectedId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn tài khoản cần khóa/mở khóa",
                    "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (id == currentUser.getId()) {
            JOptionPane.showMessageDialog(this,
                    "Không thể khóa tài khoản đang đăng nhập",
                    "Không thể thực hiện", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String status = (String) tableModel.getValueAt(table.getSelectedRow(), 5);
        boolean isCurrentlyActive = "Hoạt động".equals(status);
        String action = isCurrentlyActive ? "khóa" : "mở khóa";
        String username = (String) tableModel.getValueAt(table.getSelectedRow(), 1);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn " + action + " tài khoản \"" + username + "\" không?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            service.setActive(id, !isCurrentlyActive);
            loadData();
        }
    }

    // ===== CẬP NHẬT CHỮ NÚT KHÓA/MỞ KHÓA THEO DÒNG ĐANG CHỌN =====
    private void updateToggleButton() {
        int row = table.getSelectedRow();
        if (row == -1 || !currentUser.isAdmin()) {
            return;
        }
        String status = (String) tableModel.getValueAt(row, 5);
        if ("Hoạt động".equals(status)) {
            btnToggleActive.setText("⊘ Khóa");
            btnToggleActive.setBackground(new Color(149, 165, 166));
        } else {
            btnToggleActive.setText("✔ Mở khóa");
            btnToggleActive.setBackground(new Color(39, 174, 96));
        }
    }
}
