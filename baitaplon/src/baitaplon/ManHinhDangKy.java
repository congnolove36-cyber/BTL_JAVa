package baitaplon;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ManHinhDangKy extends JFrame {
    private JTextField txtUsername, txtHoTen, txtEmail;
    private JPasswordField txtPassword, txtConfirmPassword;
    private JComboBox<String> cboVaiTro;
    private JButton btnDangKy, btnQuayLai;
    private UserDAO userDAO;
    private ManHinhDangNhap manHinhDangNhap;
    
    private final Color MAU_XANH = new Color(41, 128, 185);
    private final Color MAU_XANH_LA = new Color(46, 204, 113);
    
    public ManHinhDangKy(ManHinhDangNhap manHinhDangNhap) {
        this.manHinhDangNhap = manHinhDangNhap;
        userDAO = new UserDAO();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Đăng Ký Tài Khoản");
        setSize(450, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        
        // Tiêu đề
        JLabel lblTitle = new JLabel("ĐĂNG KÝ TÀI KHOẢN");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(MAU_XANH);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblSubtitle = new JLabel("Tạo tài khoản mới");
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitle.setForeground(Color.GRAY);
        lblSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        mainPanel.add(lblTitle);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        mainPanel.add(lblSubtitle);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Form đăng ký
        JPanel formPanel = new JPanel(new GridLayout(6, 1, 0, 15));
        formPanel.setBackground(Color.WHITE);
        formPanel.setMaximumSize(new Dimension(350, 340));
        
        txtUsername = taoTextField("👤 Tên đăng nhập");
        txtHoTen = taoTextField("📝 Họ và tên");
        txtEmail = taoTextField("📧 Email");
        txtPassword = taoPasswordField("🔒 Mật khẩu");
        txtConfirmPassword = taoPasswordField("🔒 Xác nhận mật khẩu");
        
        // ComboBox vai trò
        JPanel vaiTroPanel = new JPanel(new BorderLayout());
        vaiTroPanel.setBackground(Color.WHITE);
        cboVaiTro = new JComboBox<>(new String[]{"👤 Người dùng", "👨‍⚕️ Bác sĩ", "👑 Quản trị viên"});
        cboVaiTro.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cboVaiTro.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        cboVaiTro.setBackground(Color.WHITE);
        vaiTroPanel.add(cboVaiTro);
        
        formPanel.add(txtUsername);
        formPanel.add(txtHoTen);
        formPanel.add(txtEmail);
        formPanel.add(txtPassword);
        formPanel.add(txtConfirmPassword);
        formPanel.add(vaiTroPanel);
        
        mainPanel.add(formPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Nút đăng ký
        btnDangKy = taoButton("ĐĂNG KÝ", MAU_XANH_LA);
        btnDangKy.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnDangKy.addActionListener(e -> dangKy());
        
        mainPanel.add(btnDangKy);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Nút quay lại
        btnQuayLai = taoButton("QUAY LẠI ĐĂNG NHẬP", MAU_XANH);
        btnQuayLai.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnQuayLai.addActionListener(e -> quayLai());
        
        mainPanel.add(btnQuayLai);
        
        add(mainPanel);
    }
    
    private JTextField taoTextField(String placeholder) {
        JTextField textField = new JTextField();
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
        textField.setText(placeholder);
        textField.setForeground(Color.GRAY);
        
        textField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (textField.getText().equals(placeholder)) {
                    textField.setText("");
                    textField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e) {
                if (textField.getText().isEmpty()) {
                    textField.setText(placeholder);
                    textField.setForeground(Color.GRAY);
                }
            }
        });
        
        return textField;
    }
    
    private JPasswordField taoPasswordField(String placeholder) {
        JPasswordField passwordField = new JPasswordField();
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
        passwordField.setEchoChar((char) 0);
        passwordField.setText(placeholder);
        passwordField.setForeground(Color.GRAY);
        
        passwordField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (String.valueOf(passwordField.getPassword()).equals(placeholder)) {
                    passwordField.setText("");
                    passwordField.setEchoChar('●');
                    passwordField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e) {
                if (passwordField.getPassword().length == 0) {
                    passwordField.setEchoChar((char) 0);
                    passwordField.setText(placeholder);
                    passwordField.setForeground(Color.GRAY);
                }
            }
        });
        
        return passwordField;
    }
    
    private JButton taoButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(350, 45));
        button.setMaximumSize(new Dimension(350, 45));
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
    
    private void dangKy() {
        String username = txtUsername.getText().trim();
        String hoTen = txtHoTen.getText().trim();
        String email = txtEmail.getText().trim();
        String password = String.valueOf(txtPassword.getPassword());
        String confirmPassword = String.valueOf(txtConfirmPassword.getPassword());
        
        // Lấy vai trò từ ComboBox
        String vaiTro = "user"; // Mặc định
        int selectedIndex = cboVaiTro.getSelectedIndex();
        if (selectedIndex == 0) vaiTro = "user";
        else if (selectedIndex == 1) vaiTro = "doctor";
        else if (selectedIndex == 2) vaiTro = "admin";
        
        // Validate
        if (username.isEmpty() || username.startsWith("👤")) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên đăng nhập!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (hoTen.isEmpty() || hoTen.startsWith("📝")) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập họ tên!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (password.isEmpty() || password.startsWith("🔒")) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mật khẩu!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Mật khẩu xác nhận không khớp!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Kiểm tra username đã tồn tại
        if (userDAO.kiemTraUsername(username)) {
            JOptionPane.showMessageDialog(this, "Tên đăng nhập đã tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Đăng ký với vai trò đã chọn
        User user = new User(username, password, hoTen, email);
        if (userDAO.dangKy(user, vaiTro)) {
            String vaiTroText = vaiTro.equals("admin") ? "Quản trị viên" : 
                               vaiTro.equals("doctor") ? "Bác sĩ" : "Người dùng";
            JOptionPane.showMessageDialog(this, 
                "Đăng ký thành công!\nVai trò: " + vaiTroText + "\nVui lòng đăng nhập.", 
                "Thành công", 
                JOptionPane.INFORMATION_MESSAGE);
            quayLai();
        } else {
            JOptionPane.showMessageDialog(this, "Đăng ký thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void quayLai() {
        this.dispose();
        manHinhDangNhap.setVisible(true);
    }
}
