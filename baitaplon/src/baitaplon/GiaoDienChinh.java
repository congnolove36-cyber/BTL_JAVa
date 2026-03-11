package baitaplon;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GiaoDienChinh extends JFrame {
    private QuanLyThuCung quanLy;
    private JTabbedPane tabbedPane;
    private User currentUser;
    private String vaiTro;
    
    // Màu sắc
    private final Color MAU_XANH_HEADER = new Color(45, 137, 186);
    private final Color MAU_XANH_LA = new Color(46, 204, 113);
    private final Color MAU_VANG = new Color(241, 196, 15);
    private final Color MAU_DO = new Color(231, 76, 60);
    private final Color MAU_XANH_DUONG = new Color(52, 152, 219);
    
    // Tab Thú Cưng
    private JTextField txtMaThuCung, txtTenThuCung, txtLoai, txtTuoi, txtGioiTinh, txtMaChuSoHuu;
    private DefaultTableModel modelThuCung;
    private JTable tableThuCung;
    
    // Tab Chủ Sở Hữu
    private JTextField txtMaChuSoHuu2, txtHoTen, txtSoDienThoai, txtEmail, txtDiaChi;
    private DefaultTableModel modelChuSoHuu;
    private JTable tableChuSoHuu;
    
    // Tab Lịch Hẹn
    private JTextField txtMaLichHen, txtMaThuCung2, txtNgayGioHen, txtLyDoKham, txtTrangThai;
    private DefaultTableModel modelLichHen;
    private JTable tableLichHen;
    
    // Tab Dashboard
    private JLabel lblTongThuCung, lblTongChuSoHuu, lblTongLichHen;
    
    public GiaoDienChinh() {
        this(null, "user");
    }
    
    public GiaoDienChinh(User user, String vaiTro) {
        this.currentUser = user;
        this.vaiTro = vaiTro;
        quanLy = new QuanLyThuCung();
        initComponents();
    }
    
    private void initComponents() {
        String tenNguoiDung = currentUser != null ? currentUser.getHoTen() : "Guest";
        String vaiTroText = vaiTro.equals("admin") ? "Quản trị viên" : 
                           vaiTro.equals("doctor") ? "Bác sĩ" : "Người dùng";
        
        setTitle("Hệ Thống Quản Lý Thú Cưng - " + tenNguoiDung + " (" + vaiTroText + ")");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Tạo menu bar với nút đăng xuất
        JMenuBar menuBar = new JMenuBar();
        JMenu menuTaiKhoan = new JMenu("👤 " + tenNguoiDung);
        menuTaiKhoan.setFont(new Font("Segoe UI", Font.BOLD, 13));
        
        JMenuItem itemThongTin = new JMenuItem("ℹ️ Thông tin tài khoản");
        itemThongTin.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        itemThongTin.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                "Tên đăng nhập: " + currentUser.getUsername() + "\n" +
                "Họ tên: " + currentUser.getHoTen() + "\n" +
                "Email: " + currentUser.getEmail() + "\n" +
                "Vai trò: " + vaiTroText,
                "Thông Tin Tài Khoản",
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        JMenuItem itemDangXuat = new JMenuItem("🚪 Đăng xuất");
        itemDangXuat.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        itemDangXuat.addActionListener(e -> dangXuat());
        
        menuTaiKhoan.add(itemThongTin);
        menuTaiKhoan.addSeparator();
        menuTaiKhoan.add(itemDangXuat);
        menuBar.add(menuTaiKhoan);
        
        setJMenuBar(menuBar);
        
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        // Dashboard - Tất cả đều xem được
        tabbedPane.addTab("📊 Dashboard", taoTabDashboard());
        
        // Phân quyền tab
        if (vaiTro.equals("admin")) {
            // ADMIN: Toàn quyền + Quản lý User
            tabbedPane.addTab("🐶 Quản Lý Thú Cưng", taoTabThuCung());
            tabbedPane.addTab("👤 Quản Lý Chủ Sở Hữu", taoTabChuSoHuu());
            tabbedPane.addTab("📅 Quản Lý Lịch Hẹn", taoTabLichHen());
            tabbedPane.addTab("📋 Hồ Sơ Khám Bệnh", taoTabHoSoKhamBenh());
            tabbedPane.addTab("👥 Quản Lý Tài Khoản", taoTabQuanLyUser());
        } else if (vaiTro.equals("doctor")) {
            // BÁC SĨ: Quản lý thú cưng và lịch hẹn
            tabbedPane.addTab("🐶 Quản Lý Thú Cưng", taoTabThuCung());
            tabbedPane.addTab("📅 Quản Lý Lịch Hẹn", taoTabLichHen());
            tabbedPane.addTab("📋 Hồ Sơ Khám Bệnh", taoTabHoSoKhamBenh());
            tabbedPane.addTab("👤 Xem Chủ Sở Hữu", taoTabXemChuSoHuu());
        } else {
            // USER: Quản lý thú cưng của mình và đặt lịch
            tabbedPane.addTab("🐶 Thú Cưng Của Tôi", taoTabThuCungCuaToi());
            tabbedPane.addTab("📅 Đặt Lịch Khám", taoTabDatLichKham());
            tabbedPane.addTab("📋 Lịch Hẹn Của Tôi", taoTabLichHenCuaToi());
        }
        
        add(tabbedPane);
        capNhatDashboard();
    }
    
    // ==================== TAB DASHBOARD ====================
    private JPanel taoTabDashboard() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        
        JLabel lblTieuDe = new JLabel("THỐNG KÊ TỔNG QUAN");
        lblTieuDe.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTieuDe.setForeground(MAU_XANH_HEADER);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3;
        panel.add(lblTieuDe, gbc);
        
        // Thông tin người dùng và nút đăng xuất
        gbc.gridy = 1;
        gbc.gridwidth = 3;
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        userPanel.setBackground(Color.WHITE);
        
        String tenNguoiDung = currentUser != null ? currentUser.getHoTen() : "Guest";
        String vaiTroText = vaiTro.equals("admin") ? "Quản trị viên" : 
                           vaiTro.equals("doctor") ? "Bác sĩ" : "Người dùng";
        
        JLabel lblUser = new JLabel("👤 " + tenNguoiDung + " - " + vaiTroText);
        lblUser.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblUser.setForeground(MAU_XANH_HEADER);
        
        JButton btnDangXuat = createStyledButton("🚪 Đăng xuất", MAU_DO);
        btnDangXuat.setPreferredSize(new Dimension(150, 35));
        btnDangXuat.addActionListener(e -> dangXuat());
        
        userPanel.add(lblUser);
        userPanel.add(btnDangXuat);
        panel.add(userPanel, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridy = 2;
        
        // Tổng thú cưng
        gbc.gridx = 0;
        panel.add(taoThongKePanel("Tổng Số Thú Cưng", "0", MAU_XANH_LA, 0), gbc);
        
        // Tổng chủ sở hữu
        gbc.gridx = 1;
        panel.add(taoThongKePanel("Tổng Số Chủ Sở Hữu", "0", MAU_XANH_DUONG, 1), gbc);
        
        // Tổng lịch hẹn
        gbc.gridx = 2;
        panel.add(taoThongKePanel("Tổng Số Lịch Hẹn", "0", MAU_VANG, 2), gbc);
        
        // Thống kê chi tiết (chỉ admin và doctor)
        if (vaiTro.equals("admin") || vaiTro.equals("doctor")) {
            gbc.gridy = 3;
            gbc.gridx = 0;
            gbc.gridwidth = 3;
            gbc.fill = GridBagConstraints.BOTH;
            panel.add(taoThongKeChiTiet(), gbc);
        }
        
        return panel;
    }
    
    private JPanel taoThongKeChiTiet() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 20, 20));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        ThongKeService thongKeService = new ThongKeService(quanLy);
        
        // Panel thống kê theo loại
        JPanel panelLoai = new JPanel(new BorderLayout());
        panelLoai.setBackground(Color.WHITE);
        panelLoai.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(MAU_XANH_HEADER, 2),
            "📊 Thống Kê Theo Loại Thú Cưng",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            MAU_XANH_HEADER
        ));
        
        JTextArea txtLoai = new JTextArea(5, 20);
        txtLoai.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtLoai.setEditable(false);
        StringBuilder sbLoai = new StringBuilder();
        for (java.util.Map.Entry<String, Integer> entry : thongKeService.thongKeTheoLoai().entrySet()) {
            sbLoai.append(String.format("• %s: %d con\n", entry.getKey(), entry.getValue()));
        }
        txtLoai.setText(sbLoai.toString());
        panelLoai.add(new JScrollPane(txtLoai), BorderLayout.CENTER);
        
        // Panel thống kê theo độ tuổi
        JPanel panelTuoi = new JPanel(new BorderLayout());
        panelTuoi.setBackground(Color.WHITE);
        panelTuoi.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(MAU_XANH_DUONG, 2),
            "📈 Thống Kê Theo Độ Tuổi",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            MAU_XANH_DUONG
        ));
        
        JTextArea txtTuoi = new JTextArea(5, 20);
        txtTuoi.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtTuoi.setEditable(false);
        StringBuilder sbTuoi = new StringBuilder();
        for (java.util.Map.Entry<String, Integer> entry : thongKeService.thongKeTheoDoTuoi().entrySet()) {
            sbTuoi.append(String.format("• %s: %d con\n", entry.getKey(), entry.getValue()));
        }
        txtTuoi.setText(sbTuoi.toString());
        panelTuoi.add(new JScrollPane(txtTuoi), BorderLayout.CENTER);
        
        panel.add(panelLoai);
        panel.add(panelTuoi);
        
        return panel;
    }
    
    private JPanel taoThongKePanel(String tieuDe, String giaTri, Color mau, int loai) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setPreferredSize(new Dimension(300, 150));
        panel.setBackground(mau);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(mau.darker(), 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel lblTieuDe = new JLabel(tieuDe);
        lblTieuDe.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTieuDe.setForeground(Color.WHITE);
        lblTieuDe.setHorizontalAlignment(SwingConstants.CENTER);
        
        JLabel lblGiaTri = new JLabel(giaTri);
        lblGiaTri.setFont(new Font("Segoe UI", Font.BOLD, 48));
        lblGiaTri.setForeground(Color.WHITE);
        lblGiaTri.setHorizontalAlignment(SwingConstants.CENTER);
        
        if (loai == 0) lblTongThuCung = lblGiaTri;
        else if (loai == 1) lblTongChuSoHuu = lblGiaTri;
        else lblTongLichHen = lblGiaTri;
        
        panel.add(lblTieuDe, BorderLayout.NORTH);
        panel.add(lblGiaTri, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void capNhatDashboard() {
        lblTongThuCung.setText(String.valueOf(quanLy.getDanhSachThuCung().size()));
        lblTongChuSoHuu.setText(String.valueOf(quanLy.getDanhSachChuSoHuu().size()));
        lblTongLichHen.setText(String.valueOf(quanLy.getDanhSachLichHen().size()));
    }
    
    // ==================== TAB THÚ CƯNG ====================
    private JPanel taoTabThuCung() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Form nhập liệu
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Thông Tin Thú Cưng"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        txtMaThuCung = new JTextField(15);
        txtTenThuCung = new JTextField(15);
        txtLoai = new JTextField(15);
        txtTuoi = new JTextField(15);
        txtGioiTinh = new JTextField(15);
        txtMaChuSoHuu = new JTextField(15);
        
        taoFormField(formPanel, gbc, "Mã thú cưng:", txtMaThuCung, 0, 0);
        taoFormField(formPanel, gbc, "Tên thú cưng:", txtTenThuCung, 0, 1);
        taoFormField(formPanel, gbc, "Loại:", txtLoai, 0, 2);
        taoFormField(formPanel, gbc, "Tuổi:", txtTuoi, 1, 0);
        taoFormField(formPanel, gbc, "Giới tính:", txtGioiTinh, 1, 1);
        taoFormField(formPanel, gbc, "Mã chủ sở hữu:", txtMaChuSoHuu, 1, 2);
        
        // Bảng
        String[] columns = {"Mã", "Tên", "Loại", "Tuổi", "Giới tính", "Mã chủ"};
        modelThuCung = new DefaultTableModel(columns, 0);
        tableThuCung = new JTable(modelThuCung);
        taoStyleTable(tableThuCung);
        
        tableThuCung.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tableThuCung.getSelectedRow();
                if (row >= 0) {
                    txtMaThuCung.setText(tableThuCung.getValueAt(row, 0).toString());
                    txtTenThuCung.setText(tableThuCung.getValueAt(row, 1).toString());
                    txtLoai.setText(tableThuCung.getValueAt(row, 2).toString());
                    txtTuoi.setText(tableThuCung.getValueAt(row, 3).toString());
                    txtGioiTinh.setText(tableThuCung.getValueAt(row, 4).toString());
                    txtMaChuSoHuu.setText(tableThuCung.getValueAt(row, 5).toString());
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(tableThuCung);
        
        // Nút chức năng
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnThem = taoButton("Thêm", MAU_XANH_LA);
        JButton btnCapNhat = taoButton("Cập nhật", MAU_VANG);
        JButton btnXoa = taoButton("Xóa", MAU_DO);
        JButton btnTimKiem = taoButton("Tìm kiếm", MAU_XANH_DUONG);
        JButton btnLamMoi = taoButton("Làm mới", MAU_XANH_DUONG);
        
        btnThem.addActionListener(e -> themThuCung());
        btnCapNhat.addActionListener(e -> capNhatThuCung());
        btnXoa.addActionListener(e -> xoaThuCung());
        btnTimKiem.addActionListener(e -> timKiemThuCung());
        btnLamMoi.addActionListener(e -> {
            lamMoiFormThuCung();
            loadDanhSachThuCung();
        });
        
        buttonPanel.add(btnThem);
        buttonPanel.add(btnCapNhat);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnTimKiem);
        buttonPanel.add(btnLamMoi);
        
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        loadDanhSachThuCung();
        
        return panel;
    }
    
    private void themThuCung() {
        try {
            if (txtMaThuCung.getText().trim().isEmpty() || txtTenThuCung.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            ThuCung tc = new ThuCung(
                txtMaThuCung.getText().trim(),
                txtTenThuCung.getText().trim(),
                txtLoai.getText().trim(),
                Integer.parseInt(txtTuoi.getText().trim()),
                txtGioiTinh.getText().trim(),
                txtMaChuSoHuu.getText().trim()
            );
            
            if (quanLy.themThuCung(tc)) {
                JOptionPane.showMessageDialog(this, "Thêm thú cưng thành công!");
                loadDanhSachThuCung();
                lamMoiFormThuCung();
                capNhatDashboard();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void capNhatThuCung() {
        try {
            if (txtMaThuCung.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn thú cưng cần cập nhật!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            ThuCung tc = new ThuCung(
                txtMaThuCung.getText().trim(),
                txtTenThuCung.getText().trim(),
                txtLoai.getText().trim(),
                Integer.parseInt(txtTuoi.getText().trim()),
                txtGioiTinh.getText().trim(),
                txtMaChuSoHuu.getText().trim()
            );
            
            if (quanLy.capNhatThuCung(tc)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
                loadDanhSachThuCung();
                lamMoiFormThuCung();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void xoaThuCung() {
        int row = tableThuCung.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn thú cưng cần xóa!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String ma = tableThuCung.getValueAt(row, 0).toString();
            if (quanLy.xoaThuCung(ma)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
                loadDanhSachThuCung();
                lamMoiFormThuCung();
                capNhatDashboard();
            } else {
                JOptionPane.showMessageDialog(this, "Xóa thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void timKiemThuCung() {
        String ten = JOptionPane.showInputDialog(this, "Nhập tên thú cưng cần tìm:");
        if (ten != null && !ten.trim().isEmpty()) {
            modelThuCung.setRowCount(0);
            for (ThuCung tc : quanLy.getDanhSachThuCung()) {
                if (tc.getTenThuCung().toLowerCase().contains(ten.toLowerCase())) {
                    modelThuCung.addRow(new Object[]{
                        tc.getMaThuCung(), tc.getTenThuCung(), tc.getLoai(),
                        tc.getTuoi(), tc.getGioiTinh(), tc.getMaChuSoHuu()
                    });
                }
            }
        }
    }
    
    private void loadDanhSachThuCung() {
        modelThuCung.setRowCount(0);
        for (ThuCung tc : quanLy.getDanhSachThuCung()) {
            modelThuCung.addRow(new Object[]{
                tc.getMaThuCung(), tc.getTenThuCung(), tc.getLoai(),
                tc.getTuoi(), tc.getGioiTinh(), tc.getMaChuSoHuu()
            });
        }
    }
    
    private void lamMoiFormThuCung() {
        txtMaThuCung.setText("");
        txtTenThuCung.setText("");
        txtLoai.setText("");
        txtTuoi.setText("");
        txtGioiTinh.setText("");
        txtMaChuSoHuu.setText("");
    }
    
    // ==================== TAB CHỦ SỞ HỮU ====================
    private JPanel taoTabChuSoHuu() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Thông Tin Chủ Sở Hữu"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        txtMaChuSoHuu2 = new JTextField(15);
        txtHoTen = new JTextField(15);
        txtSoDienThoai = new JTextField(15);
        txtEmail = new JTextField(15);
        txtDiaChi = new JTextField(15);
        
        taoFormField(formPanel, gbc, "Mã chủ sở hữu:", txtMaChuSoHuu2, 0, 0);
        taoFormField(formPanel, gbc, "Họ tên:", txtHoTen, 0, 1);
        taoFormField(formPanel, gbc, "Số điện thoại:", txtSoDienThoai, 0, 2);
        taoFormField(formPanel, gbc, "Email:", txtEmail, 1, 0);
        taoFormField(formPanel, gbc, "Địa chỉ:", txtDiaChi, 1, 1);
        
        // Bảng
        String[] columns = {"Mã", "Họ tên", "SĐT", "Địa chỉ", "Email"};
        modelChuSoHuu = new DefaultTableModel(columns, 0);
        tableChuSoHuu = new JTable(modelChuSoHuu);
        taoStyleTable(tableChuSoHuu);
        
        tableChuSoHuu.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tableChuSoHuu.getSelectedRow();
                if (row >= 0) {
                    txtMaChuSoHuu2.setText(tableChuSoHuu.getValueAt(row, 0).toString());
                    txtHoTen.setText(tableChuSoHuu.getValueAt(row, 1).toString());
                    txtSoDienThoai.setText(tableChuSoHuu.getValueAt(row, 2).toString());
                    txtDiaChi.setText(tableChuSoHuu.getValueAt(row, 3).toString());
                    txtEmail.setText(tableChuSoHuu.getValueAt(row, 4).toString());
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(tableChuSoHuu);
        
        // Nút
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnThem = taoButton("Thêm", MAU_XANH_LA);
        JButton btnCapNhat = taoButton("Cập nhật", MAU_VANG);
        JButton btnXoa = taoButton("Xóa", MAU_DO);
        JButton btnLamMoi = taoButton("Làm mới", MAU_XANH_DUONG);
        
        btnThem.addActionListener(e -> themChuSoHuu());
        btnCapNhat.addActionListener(e -> capNhatChuSoHuu());
        btnXoa.addActionListener(e -> xoaChuSoHuu());
        btnLamMoi.addActionListener(e -> {
            lamMoiFormChuSoHuu();
            loadDanhSachChuSoHuu();
        });
        
        buttonPanel.add(btnThem);
        buttonPanel.add(btnCapNhat);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);
        
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        loadDanhSachChuSoHuu();
        
        return panel;
    }
    
    private void themChuSoHuu() {
        try {
            if (txtMaChuSoHuu2.getText().trim().isEmpty() || txtHoTen.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            ChuSoHuu csh = new ChuSoHuu(
                txtMaChuSoHuu2.getText().trim(),
                txtHoTen.getText().trim(),
                txtSoDienThoai.getText().trim(),
                txtDiaChi.getText().trim(),
                txtEmail.getText().trim()
            );
            
            if (quanLy.themChuSoHuu(csh)) {
                JOptionPane.showMessageDialog(this, "Thêm chủ sở hữu thành công!");
                loadDanhSachChuSoHuu();
                lamMoiFormChuSoHuu();
                capNhatDashboard();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void capNhatChuSoHuu() {
        try {
            if (txtMaChuSoHuu2.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn chủ sở hữu cần cập nhật!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            ChuSoHuu csh = new ChuSoHuu(
                txtMaChuSoHuu2.getText().trim(),
                txtHoTen.getText().trim(),
                txtSoDienThoai.getText().trim(),
                txtDiaChi.getText().trim(),
                txtEmail.getText().trim()
            );
            
            if (quanLy.capNhatChuSoHuu(csh)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
                loadDanhSachChuSoHuu();
                lamMoiFormChuSoHuu();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void xoaChuSoHuu() {
        int row = tableChuSoHuu.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn chủ sở hữu cần xóa!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String ma = tableChuSoHuu.getValueAt(row, 0).toString();
            if (quanLy.xoaChuSoHuu(ma)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
                loadDanhSachChuSoHuu();
                lamMoiFormChuSoHuu();
                capNhatDashboard();
            } else {
                JOptionPane.showMessageDialog(this, "Xóa thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void loadDanhSachChuSoHuu() {
        modelChuSoHuu.setRowCount(0);
        for (ChuSoHuu csh : quanLy.getDanhSachChuSoHuu()) {
            modelChuSoHuu.addRow(new Object[]{
                csh.getMaChuSoHuu(), csh.getHoTen(), csh.getSoDienThoai(),
                csh.getDiaChi(), csh.getEmail()
            });
        }
    }
    
    private void lamMoiFormChuSoHuu() {
        txtMaChuSoHuu2.setText("");
        txtHoTen.setText("");
        txtSoDienThoai.setText("");
        txtEmail.setText("");
        txtDiaChi.setText("");
    }
    
    // ==================== TAB LỊCH HẸN ====================
    private JPanel taoTabLichHen() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Thông Tin Lịch Hẹn"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        txtMaLichHen = new JTextField(15);
        txtMaThuCung2 = new JTextField(15);
        txtNgayGioHen = new JTextField(15);
        txtLyDoKham = new JTextField(15);
        txtTrangThai = new JTextField(15);
        
        taoFormField(formPanel, gbc, "Mã lịch hẹn:", txtMaLichHen, 0, 0);
        taoFormField(formPanel, gbc, "Mã thú cưng:", txtMaThuCung2, 0, 1);
        taoFormField(formPanel, gbc, "Ngày giờ hẹn:", txtNgayGioHen, 0, 2);
        taoFormField(formPanel, gbc, "Lý do khám:", txtLyDoKham, 1, 0);
        taoFormField(formPanel, gbc, "Trạng thái:", txtTrangThai, 1, 1);
        
        // Bảng
        String[] columns = {"Mã lịch hẹn", "Mã thú cưng", "Ngày giờ", "Lý do", "Trạng thái"};
        modelLichHen = new DefaultTableModel(columns, 0);
        tableLichHen = new JTable(modelLichHen);
        taoStyleTable(tableLichHen);
        
        tableLichHen.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tableLichHen.getSelectedRow();
                if (row >= 0) {
                    txtMaLichHen.setText(tableLichHen.getValueAt(row, 0).toString());
                    txtMaThuCung2.setText(tableLichHen.getValueAt(row, 1).toString());
                    txtNgayGioHen.setText(tableLichHen.getValueAt(row, 2).toString());
                    txtLyDoKham.setText(tableLichHen.getValueAt(row, 3).toString());
                    txtTrangThai.setText(tableLichHen.getValueAt(row, 4).toString());
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(tableLichHen);
        
        // Nút
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnThem = taoButton("Thêm", MAU_XANH_LA);
        JButton btnCapNhat = taoButton("Cập nhật", MAU_VANG);
        JButton btnXoa = taoButton("Xóa", MAU_DO);
        JButton btnLamMoi = taoButton("Làm mới", MAU_XANH_DUONG);
        
        btnThem.addActionListener(e -> themLichHen());
        btnCapNhat.addActionListener(e -> capNhatLichHen());
        btnXoa.addActionListener(e -> xoaLichHen());
        btnLamMoi.addActionListener(e -> {
            lamMoiFormLichHen();
            loadDanhSachLichHen();
        });
        
        buttonPanel.add(btnThem);
        buttonPanel.add(btnCapNhat);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);
        
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        loadDanhSachLichHen();
        
        return panel;
    }
    
    private void themLichHen() {
        try {
            if (txtMaLichHen.getText().trim().isEmpty() || txtMaThuCung2.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime ngayGio = LocalDateTime.parse(txtNgayGioHen.getText().trim(), formatter);
            
            LichHen lh = new LichHen(
                txtMaLichHen.getText().trim(),
                txtMaThuCung2.getText().trim(),
                ngayGio,
                txtLyDoKham.getText().trim(),
                txtTrangThai.getText().trim()
            );
            
            if (quanLy.themLichHen(lh)) {
                JOptionPane.showMessageDialog(this, "Thêm lịch hẹn thành công!");
                loadDanhSachLichHen();
                lamMoiFormLichHen();
                capNhatDashboard();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage() + "\nĐịnh dạng ngày giờ: yyyy-MM-dd HH:mm", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void capNhatLichHen() {
        try {
            if (txtMaLichHen.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn lịch hẹn cần cập nhật!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime ngayGio = LocalDateTime.parse(txtNgayGioHen.getText().trim(), formatter);
            
            LichHen lh = new LichHen(
                txtMaLichHen.getText().trim(),
                txtMaThuCung2.getText().trim(),
                ngayGio,
                txtLyDoKham.getText().trim(),
                txtTrangThai.getText().trim()
            );
            
            // Cập nhật trong danh sách
            boolean found = false;
            for (int i = 0; i < quanLy.getDanhSachLichHen().size(); i++) {
                if (quanLy.getDanhSachLichHen().get(i).getMaLichHen().equals(lh.getMaLichHen())) {
                    quanLy.getDanhSachLichHen().set(i, lh);
                    found = true;
                    break;
                }
            }
            
            if (found) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
                loadDanhSachLichHen();
                lamMoiFormLichHen();
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy lịch hẹn!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void xoaLichHen() {
        int row = tableLichHen.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn lịch hẹn cần xóa!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String ma = tableLichHen.getValueAt(row, 0).toString();
            if (quanLy.xoaLichHen(ma)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
                loadDanhSachLichHen();
                lamMoiFormLichHen();
                capNhatDashboard();
            } else {
                JOptionPane.showMessageDialog(this, "Xóa thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void loadDanhSachLichHen() {
        modelLichHen.setRowCount(0);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        for (LichHen lh : quanLy.getDanhSachLichHen()) {
            modelLichHen.addRow(new Object[]{
                lh.getMaLichHen(), lh.getMaThuCung(),
                lh.getNgayGioHen().format(formatter),
                lh.getLyDoKham(), lh.getTrangThai()
            });
        }
    }
    
    private void lamMoiFormLichHen() {
        txtMaLichHen.setText("");
        txtMaThuCung2.setText("");
        txtNgayGioHen.setText("");
        txtLyDoKham.setText("");
        txtTrangThai.setText("");
    }
    
    // ==================== HÀM HỖ TRỢ ====================
    private void taoFormField(JPanel panel, GridBagConstraints gbc, String label, JTextField textField, int row, int col) {
        gbc.gridx = col * 2;
        gbc.gridy = row;
        gbc.weightx = 0.3;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(lbl, gbc);
        
        gbc.gridx = col * 2 + 1;
        gbc.weightx = 0.7;
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(textField, gbc);
    }
    
    private JButton taoButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(120, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Bo góc nhẹ
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color.darker(), 1, true),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        
        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.darker());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private void taoStyleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(30);
        table.setSelectionBackground(new Color(52, 152, 219));
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(new Color(189, 195, 199));
        
        // Header style
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(MAU_XANH_HEADER);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(0, 35));
        
        // Center align
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }
    
    // ==================== TAB QUẢN LÝ USER (CHỈ ADMIN) ====================
    private JPanel taoTabQuanLyUser() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Bảng user
        String[] columns = {"Username", "Họ tên", "Email", "Vai trò", "Ngày tạo"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        taoStyleTable(table);
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh Sách Tài Khoản"));
        
        // Load dữ liệu user
        UserDAO userDAO = new UserDAO();
        for (User u : userDAO.layDanhSachUser()) {
            model.addRow(new Object[]{
                u.getUsername(), u.getHoTen(), u.getEmail(), 
                u.getVaiTro(), "2026-03-01"
            });
        }
        
        // Nút chức năng
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton btnXoa = createStyledButton("🗑️ Xóa Tài Khoản", MAU_DO);
        JButton btnLamMoi = createStyledButton("🔄 Làm mới", MAU_XANH_DUONG);
        
        btnXoa.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                String username = table.getValueAt(row, 0).toString();
                if (username.equals("admin")) {
                    JOptionPane.showMessageDialog(this, "Không thể xóa tài khoản admin!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int confirm = JOptionPane.showConfirmDialog(this, "Xóa tài khoản: " + username + "?", "Xác nhận", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    if (userDAO.xoaUser(username)) {
                        model.removeRow(row);
                        JOptionPane.showMessageDialog(this, "Xóa thành công!");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn tài khoản cần xóa!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            }
        });
        
        btnLamMoi.addActionListener(e -> {
            model.setRowCount(0);
            for (User u : userDAO.layDanhSachUser()) {
                model.addRow(new Object[]{
                    u.getUsername(), u.getHoTen(), u.getEmail(), 
                    u.getVaiTro(), "2026-03-01"
                });
            }
        });
        
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);
        
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        return mainPanel;
    }
    
    // ==================== TAB XEM CHỦ SỞ HỮU (BÁC SĨ) ====================
    private JPanel taoTabXemChuSoHuu() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        String[] columns = {"Mã", "Họ tên", "SĐT", "Địa chỉ", "Email"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        taoStyleTable(table);
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh Sách Chủ Sở Hữu (Chỉ xem)"));
        
        // Load dữ liệu
        for (ChuSoHuu csh : quanLy.getDanhSachChuSoHuu()) {
            model.addRow(new Object[]{
                csh.getMaChuSoHuu(), csh.getHoTen(), csh.getSoDienThoai(),
                csh.getDiaChi(), csh.getEmail()
            });
        }
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(Color.WHITE);
        JButton btnLamMoi = createStyledButton("🔄 Làm mới", MAU_XANH_DUONG);
        btnLamMoi.addActionListener(e -> {
            model.setRowCount(0);
            for (ChuSoHuu csh : quanLy.getDanhSachChuSoHuu()) {
                model.addRow(new Object[]{
                    csh.getMaChuSoHuu(), csh.getHoTen(), csh.getSoDienThoai(),
                    csh.getDiaChi(), csh.getEmail()
                });
            }
        });
        buttonPanel.add(btnLamMoi);
        
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        return mainPanel;
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(150, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.darker());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    // ==================== TAB THÚ CƯNG CỦA TÔI (USER) ====================
    private JPanel taoTabThuCungCuaToi() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Form thêm thú cưng
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Thêm Thú Cưng Mới"));
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JTextField txtMa = new JTextField(15);
        JTextField txtTen = new JTextField(15);
        JTextField txtLoai = new JTextField(15);
        JTextField txtTuoi = new JTextField(15);
        JTextField txtGioiTinh = new JTextField(15);
        
        taoFormField(formPanel, gbc, "Mã thú cưng:", txtMa, 0, 0);
        taoFormField(formPanel, gbc, "Tên thú cưng:", txtTen, 0, 1);
        taoFormField(formPanel, gbc, "Loại:", txtLoai, 0, 2);
        taoFormField(formPanel, gbc, "Tuổi:", txtTuoi, 1, 0);
        taoFormField(formPanel, gbc, "Giới tính:", txtGioiTinh, 1, 1);
        
        // Bảng thú cưng
        String[] columns = {"Mã", "Tên", "Loại", "Tuổi", "Giới tính"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        taoStyleTable(table);
        
        // Load thú cưng của user hiện tại
        String maChuSoHuu = currentUser != null ? currentUser.getUsername() : "USER";
        for (ThuCung tc : quanLy.getDanhSachThuCung()) {
            if (tc.getMaChuSoHuu().equals(maChuSoHuu)) {
                model.addRow(new Object[]{
                    tc.getMaThuCung(), tc.getTenThuCung(), tc.getLoai(),
                    tc.getTuoi(), tc.getGioiTinh()
                });
            }
        }
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh Sách Thú Cưng Của Tôi"));
        
        // Nút chức năng
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton btnThem = createStyledButton("➕ Thêm", MAU_XANH_LA);
        JButton btnXoa = createStyledButton("🗑️ Xóa", MAU_DO);
        JButton btnLamMoi = createStyledButton("🔄 Làm mới", MAU_XANH_DUONG);
        
        btnThem.addActionListener(e -> {
            try {
                ThuCung tc = new ThuCung(
                    txtMa.getText().trim(),
                    txtTen.getText().trim(),
                    txtLoai.getText().trim(),
                    Integer.parseInt(txtTuoi.getText().trim()),
                    txtGioiTinh.getText().trim(),
                    maChuSoHuu
                );
                if (quanLy.themThuCung(tc)) {
                    model.addRow(new Object[]{tc.getMaThuCung(), tc.getTenThuCung(), 
                        tc.getLoai(), tc.getTuoi(), tc.getGioiTinh()});
                    JOptionPane.showMessageDialog(this, "Thêm thú cưng thành công!");
                    txtMa.setText(""); txtTen.setText(""); txtLoai.setText(""); 
                    txtTuoi.setText(""); txtGioiTinh.setText("");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
            }
        });
        
        btnXoa.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                String ma = table.getValueAt(row, 0).toString();
                if (quanLy.xoaThuCung(ma)) {
                    model.removeRow(row);
                    JOptionPane.showMessageDialog(this, "Xóa thành công!");
                }
            }
        });
        
        btnLamMoi.addActionListener(e -> {
            model.setRowCount(0);
            for (ThuCung tc : quanLy.getDanhSachThuCung()) {
                if (tc.getMaChuSoHuu().equals(maChuSoHuu)) {
                    model.addRow(new Object[]{
                        tc.getMaThuCung(), tc.getTenThuCung(), tc.getLoai(),
                        tc.getTuoi(), tc.getGioiTinh()
                    });
                }
            }
        });
        
        buttonPanel.add(btnThem);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);
        
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        return mainPanel;
    }
    
    // ==================== TAB ĐẶT LỊCH KHÁM (USER) ====================
    private JPanel taoTabDatLichKham() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Đặt Lịch Khám Mới"));
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JTextField txtMaLich = new JTextField(15);
        JTextField txtMaThuCung = new JTextField(15);
        JTextField txtNgayGio = new JTextField(15);
        JTextField txtLyDo = new JTextField(15);
        
        taoFormField(formPanel, gbc, "Mã lịch hẹn:", txtMaLich, 0, 0);
        taoFormField(formPanel, gbc, "Mã thú cưng:", txtMaThuCung, 0, 1);
        taoFormField(formPanel, gbc, "Ngày giờ (yyyy-MM-dd HH:mm):", txtNgayGio, 0, 2);
        taoFormField(formPanel, gbc, "Lý do khám:", txtLyDo, 1, 0);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(Color.WHITE);
        JButton btnDatLich = createStyledButton("📅 Đặt Lịch", MAU_XANH_LA);
        
        btnDatLich.addActionListener(e -> {
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                LocalDateTime ngayGio = LocalDateTime.parse(txtNgayGio.getText().trim(), formatter);
                
                LichHen lh = new LichHen(
                    txtMaLich.getText().trim(),
                    txtMaThuCung.getText().trim(),
                    ngayGio,
                    txtLyDo.getText().trim(),
                    "Chờ xác nhận"
                );
                
                if (quanLy.themLichHen(lh)) {
                    JOptionPane.showMessageDialog(this, 
                        "Đặt lịch thành công!\nTrạng thái: Chờ xác nhận", 
                        "Thành công", 
                        JOptionPane.INFORMATION_MESSAGE);
                    txtMaLich.setText(""); txtMaThuCung.setText(""); 
                    txtNgayGio.setText(""); txtLyDo.setText("");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, 
                    "Lỗi: " + ex.getMessage() + "\nĐịnh dạng: yyyy-MM-dd HH:mm", 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });
        
        buttonPanel.add(btnDatLich);
        
        JLabel lblHuongDan = new JLabel("<html><center>💡 Hướng dẫn:<br>" +
            "1. Nhập mã thú cưng của bạn<br>" +
            "2. Chọn ngày giờ khám (VD: 2026-03-15 09:00)<br>" +
            "3. Nhập lý do khám<br>" +
            "4. Click Đặt Lịch</center></html>");
        lblHuongDan.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblHuongDan.setForeground(Color.GRAY);
        lblHuongDan.setHorizontalAlignment(SwingConstants.CENTER);
        
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(lblHuongDan, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        return mainPanel;
    }
    
    // ==================== TAB LỊCH HẸN CỦA TÔI (USER) ====================
    private JPanel taoTabLichHenCuaToi() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        String[] columns = {"Mã lịch", "Mã thú cưng", "Ngày giờ", "Lý do", "Trạng thái"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        taoStyleTable(table);
        
        // Load lịch hẹn của user
        String maChuSoHuu = currentUser != null ? currentUser.getUsername() : "USER";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        
        for (LichHen lh : quanLy.getDanhSachLichHen()) {
            // Kiểm tra thú cưng có thuộc user không
            ThuCung tc = quanLy.timThuCung(lh.getMaThuCung());
            if (tc != null && tc.getMaChuSoHuu().equals(maChuSoHuu)) {
                model.addRow(new Object[]{
                    lh.getMaLichHen(), lh.getMaThuCung(),
                    lh.getNgayGioHen().format(formatter),
                    lh.getLyDoKham(), lh.getTrangThai()
                });
            }
        }
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Lịch Hẹn Của Tôi"));
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(Color.WHITE);
        JButton btnLamMoi = createStyledButton("🔄 Làm mới", MAU_XANH_DUONG);
        
        btnLamMoi.addActionListener(e -> {
            model.setRowCount(0);
            for (LichHen lh : quanLy.getDanhSachLichHen()) {
                ThuCung tc = quanLy.timThuCung(lh.getMaThuCung());
                if (tc != null && tc.getMaChuSoHuu().equals(maChuSoHuu)) {
                    model.addRow(new Object[]{
                        lh.getMaLichHen(), lh.getMaThuCung(),
                        lh.getNgayGioHen().format(formatter),
                        lh.getLyDoKham(), lh.getTrangThai()
                    });
                }
            }
        });
        
        buttonPanel.add(btnLamMoi);
        
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        return mainPanel;
    }

    // ==================== TAB HỒ SƠ KHÁM BỆNH (ADMIN & DOCTOR) ====================
    private JPanel taoTabHoSoKhamBenh() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Form thêm hồ sơ
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Thông Tin Hồ Sơ Khám Bệnh"));
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JTextField txtMaHoSo = new JTextField(15);
        JTextField txtMaThuCung = new JTextField(15);
        JTextField txtNgayKham = new JTextField(15);
        JTextField txtChuanDoan = new JTextField(15);
        JTextField txtDieuTri = new JTextField(15);
        JTextField txtThuoc = new JTextField(15);
        JTextField txtChiPhi = new JTextField(15);
        
        taoFormField(formPanel, gbc, "Mã hồ sơ:", txtMaHoSo, 0, 0);
        taoFormField(formPanel, gbc, "Mã thú cưng:", txtMaThuCung, 0, 1);
        taoFormField(formPanel, gbc, "Ngày khám (yyyy-MM-dd):", txtNgayKham, 0, 2);
        taoFormField(formPanel, gbc, "Chuẩn đoán:", txtChuanDoan, 1, 0);
        taoFormField(formPanel, gbc, "Điều trị:", txtDieuTri, 1, 1);
        taoFormField(formPanel, gbc, "Thuốc:", txtThuoc, 1, 2);
        taoFormField(formPanel, gbc, "Chi phí (VNĐ):", txtChiPhi, 2, 0);
        
        // Bảng hồ sơ
        String[] columns = {"Mã hồ sơ", "Mã thú cưng", "Ngày khám", "Chuẩn đoán", "Điều trị", "Thuốc", "Chi phí"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        taoStyleTable(table);
        
        // Load dữ liệu
        HoSoKhamBenhDAO hoSoDAO = new HoSoKhamBenhDAO();
        for (HoSoKhamBenh hs : hoSoDAO.layDanhSach()) {
            model.addRow(new Object[]{
                hs.getMaHoSo(), hs.getMaThuCung(), hs.getNgayKham(),
                hs.getChuanDoan(), hs.getDieuTri(), hs.getThuoc(),
                String.format("%,.0f", hs.getChiPhi())
            });
        }
        
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    txtMaHoSo.setText(table.getValueAt(row, 0).toString());
                    txtMaThuCung.setText(table.getValueAt(row, 1).toString());
                    txtNgayKham.setText(table.getValueAt(row, 2).toString());
                    txtChuanDoan.setText(table.getValueAt(row, 3).toString());
                    txtDieuTri.setText(table.getValueAt(row, 4).toString());
                    txtThuoc.setText(table.getValueAt(row, 5).toString());
                    txtChiPhi.setText(table.getValueAt(row, 6).toString().replace(",", ""));
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Danh Sách Hồ Sơ Khám Bệnh"));
        
        // Nút chức năng
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton btnThem = createStyledButton("➕ Thêm", MAU_XANH_LA);
        JButton btnXoa = createStyledButton("🗑️ Xóa", MAU_DO);
        JButton btnLamMoi = createStyledButton("🔄 Làm mới", MAU_XANH_DUONG);
        JButton btnTimKiem = createStyledButton("🔍 Tìm theo thú cưng", MAU_XANH_DUONG);
        
        btnThem.addActionListener(e -> {
            try {
                HoSoKhamBenh hs = new HoSoKhamBenh(
                    txtMaHoSo.getText().trim(),
                    txtMaThuCung.getText().trim(),
                    txtNgayKham.getText().trim(),
                    txtChuanDoan.getText().trim(),
                    txtDieuTri.getText().trim(),
                    txtThuoc.getText().trim(),
                    Double.parseDouble(txtChiPhi.getText().trim())
                );
                
                if (hoSoDAO.themHoSo(hs)) {
                    model.addRow(new Object[]{
                        hs.getMaHoSo(), hs.getMaThuCung(), hs.getNgayKham(),
                        hs.getChuanDoan(), hs.getDieuTri(), hs.getThuoc(),
                        String.format("%,.0f", hs.getChiPhi())
                    });
                    JOptionPane.showMessageDialog(this, "Thêm hồ sơ thành công!");
                    txtMaHoSo.setText(""); txtMaThuCung.setText(""); txtNgayKham.setText("");
                    txtChuanDoan.setText(""); txtDieuTri.setText(""); txtThuoc.setText(""); txtChiPhi.setText("");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnXoa.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                String ma = table.getValueAt(row, 0).toString();
                int confirm = JOptionPane.showConfirmDialog(this, "Xóa hồ sơ này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION && hoSoDAO.xoaHoSo(ma)) {
                    model.removeRow(row);
                    JOptionPane.showMessageDialog(this, "Xóa thành công!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn hồ sơ cần xóa!");
            }
        });
        
        btnLamMoi.addActionListener(e -> {
            model.setRowCount(0);
            for (HoSoKhamBenh hs : hoSoDAO.layDanhSach()) {
                model.addRow(new Object[]{
                    hs.getMaHoSo(), hs.getMaThuCung(), hs.getNgayKham(),
                    hs.getChuanDoan(), hs.getDieuTri(), hs.getThuoc(),
                    String.format("%,.0f", hs.getChiPhi())
                });
            }
        });
        
        btnTimKiem.addActionListener(e -> {
            String maThuCung = JOptionPane.showInputDialog(this, "Nhập mã thú cưng:");
            if (maThuCung != null && !maThuCung.trim().isEmpty()) {
                model.setRowCount(0);
                for (HoSoKhamBenh hs : hoSoDAO.layHoSoTheoThuCung(maThuCung.trim())) {
                    model.addRow(new Object[]{
                        hs.getMaHoSo(), hs.getMaThuCung(), hs.getNgayKham(),
                        hs.getChuanDoan(), hs.getDieuTri(), hs.getThuoc(),
                        String.format("%,.0f", hs.getChiPhi())
                    });
                }
            }
        });
        
        buttonPanel.add(btnThem);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnTimKiem);
        buttonPanel.add(btnLamMoi);
        
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        return mainPanel;
    }
    
    // ==================== ĐĂNG XUẤT ====================
    private void dangXuat() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Bạn có chắc muốn đăng xuất?",
            "Xác nhận đăng xuất",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            ManHinhDangNhap dangNhap = new ManHinhDangNhap();
            dangNhap.setVisible(true);
        }
    }
}
