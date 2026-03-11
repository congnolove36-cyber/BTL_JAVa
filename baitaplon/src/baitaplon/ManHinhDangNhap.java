package baitaplon;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ManHinhDangNhap extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnDangNhap, btnDangKy;
    private UserDAO userDAO;
    
    private final Color MAU_XANH = new Color(41, 128, 185);
    private final Color MAU_XANH_LA = new Color(46, 204, 113);
    
    public ManHinhDangNhap() {
        try {
            userDAO = new UserDAO();
            initComponents();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, 
                "Lỗi khởi tạo ứng dụng!\n" +
                "Vui lòng kiểm tra:\n" +
                "1. MySQL đã chạy chưa?\n" +
                "2. Database 'vetclinic' đã tạo chưa?\n" +
                "3. MySQL JDBC Driver đã thêm vào Libraries chưa?\n\n" +
                "Chi tiết lỗi: " + ex.getMessage(), 
                "Lỗi Khởi Tạo", 
                JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
            System.exit(1);
        }
    }
    
    private void initComponents() {
        setTitle("Đăng Nhập - Hệ Thống Quản Lý Thú Cưng");
        setSize(450, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        
        // Logo/Icon
        JLabel lblIcon = new JLabel("🐾");
        lblIcon.setFont(new Font("Segoe UI", Font.PLAIN, 80));
        lblIcon.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Tiêu đề
        JLabel lblTitle = new JLabel("PHÒNG KHÁM THÚ Y");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(MAU_XANH);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblSubtitle = new JLabel("Hệ Thống Quản Lý");
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitle.setForeground(Color.GRAY);
        lblSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        mainPanel.add(lblIcon);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(lblTitle);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        mainPanel.add(lblSubtitle);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 40)));
        
        // Form đăng nhập
        JPanel formPanel = new JPanel(new GridLayout(2, 1, 0, 15));
        formPanel.setBackground(Color.WHITE);
        formPanel.setMaximumSize(new Dimension(350, 120));
        
        txtUsername = taoTextField("👤 Tên đăng nhập");
        txtPassword = taoPasswordField("🔒 Mật khẩu");
        
        formPanel.add(txtUsername);
        formPanel.add(txtPassword);
        
        mainPanel.add(formPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Nút đăng nhập
        btnDangNhap = taoButton("ĐĂNG NHẬP", MAU_XANH);
        btnDangNhap.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnDangNhap.addActionListener(e -> dangNhap());
        
        mainPanel.add(btnDangNhap);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Nút đăng ký
        btnDangKy = taoButton("ĐĂNG KÝ TÀI KHOẢN", MAU_XANH_LA);
        btnDangKy.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnDangKy.addActionListener(e -> moManHinhDangKy());
        
        mainPanel.add(btnDangKy);
        
        // Enter để đăng nhập
        txtPassword.addActionListener(e -> dangNhap());
        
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
    
    private void dangNhap() {
        try {
            String username = txtUsername.getText().trim();
            String password = String.valueOf(txtPassword.getPassword());
            
            if (username.isEmpty() || username.startsWith("👤") || 
                password.isEmpty() || password.startsWith("🔒")) {
                JOptionPane.showMessageDialog(this, 
                    "Vui lòng nhập đầy đủ thông tin!", 
                    "Cảnh báo", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            User user = userDAO.dangNhap(username, password);
            if (user != null) {
                String vaiTro = userDAO.layVaiTro(username);
                String vaiTroText = vaiTro.equals("admin") ? "Quản trị viên" : 
                                   vaiTro.equals("doctor") ? "Bác sĩ" : "Người dùng";
                
                JOptionPane.showMessageDialog(this, 
                    "Đăng nhập thành công!\nXin chào, " + user.getHoTen() + "\nVai trò: " + vaiTroText, 
                    "Thành công", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                // Mở giao diện chính với vai trò
                this.dispose();
                GiaoDienChinh giaoDien = new GiaoDienChinh(user, vaiTro);
                giaoDien.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Sai tên đăng nhập hoặc mật khẩu!", 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Lỗi kết nối database!\n" +
                "Vui lòng kiểm tra:\n" +
                "1. MySQL đã chạy chưa?\n" +
                "2. Database 'vetclinic' đã tạo chưa?\n" +
                "3. Thông tin kết nối trong DatabaseConnection.java\n\n" +
                "Chi tiết lỗi: " + ex.getMessage(), 
                "Lỗi Database", 
                JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    
    private void moManHinhDangKy() {
        ManHinhDangKy dangKy = new ManHinhDangKy(this);
        dangKy.setVisible(true);
        this.setVisible(false);
    }
}
