package GUI;

import javax.swing.*;
import models.Customer;
import services.CustomerService;
import services.SessionManager;
import java.awt.*;

/**
 * Panel Profile cho Khách hàng
 * Cập nhật thông tin + Đổi mật khẩu
 * 
 * @author xuanbachnoob
 */
public class JPanel_profile extends javax.swing.JPanel {

    private CustomerService customerService;
    private SessionManager sessionManager;
    private Customer currentCustomer;
    
    public JPanel_profile() {
        customerService = new CustomerService();
        sessionManager = SessionManager.getInstance();
        
        initComponents();
        loadCustomerInfo();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        
        // Panel trái: Cập nhật thông tin
        panelLeft = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        
        txtMaKH = new javax.swing.JTextField();
        txtUsername = new javax.swing.JTextField();
        txtHoTen = new javax.swing.JTextField();
        txtSDT = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtDiaChi = new javax.swing.JTextField();
        cboGioiTinh = new javax.swing.JComboBox<>();
        
        btnCapNhat = new javax.swing.JButton();
        
        // Panel phải: Đổi mật khẩu
        panelRight = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        
        txtMatKhauCu = new javax.swing.JPasswordField();
        txtMatKhauMoi = new javax.swing.JPasswordField();
        txtXacNhanMK = new javax.swing.JPasswordField();
        
        btnDoiMatKhau = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(900, 600));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 20));
        jLabel1.setText("THÔNG TIN CÁ NHÂN");

        // ===== PANEL TRÁI: CẬP NHẬT THÔNG TIN =====
        panelLeft.setBorder(javax.swing.BorderFactory.createTitledBorder(
            javax.swing.BorderFactory.createEtchedBorder(),
            "Cập nhật thông tin",
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
            javax.swing.border.TitledBorder.DEFAULT_POSITION,
            new java.awt.Font("Segoe UI", 1, 14)));

        jLabel2.setText("Mã khách hàng:");
        jLabel3.setText("Username:");
        jLabel4.setText("Họ và tên:");
        jLabel5.setText("Số điện thoại:");
        jLabel6.setText("Email:");
        jLabel7.setText("Địa chỉ:");
        jLabel8.setText("Giới tính:");

        txtMaKH.setEditable(false);
        txtMaKH.setBackground(new Color(240, 240, 240));
        
        txtUsername.setEditable(false);
        txtUsername.setBackground(new Color(240, 240, 240));
        txtUsername.setToolTipText("Username không thể thay đổi");

        cboGioiTinh.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { 
            "MALE", "FEMALE", "OTHER" 
        }));

        btnCapNhat.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnCapNhat.setText("Cập nhật thông tin");
        btnCapNhat.setBackground(new java.awt.Color(34, 139, 34));
        btnCapNhat.setForeground(Color.WHITE);
        btnCapNhat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCapNhatActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelLeftLayout = new javax.swing.GroupLayout(panelLeft);
        panelLeft.setLayout(panelLeftLayout);
        panelLeftLayout.setHorizontalGroup(
            panelLeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLeftLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelLeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addGap(18, 18, 18)
                .addGroup(panelLeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtMaKH, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSDT, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDiaChi, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboGioiTinh, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCapNhat, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        panelLeftLayout.setVerticalGroup(
            panelLeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLeftLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelLeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtMaKH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(panelLeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(panelLeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtHoTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(panelLeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtSDT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(panelLeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(panelLeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtDiaChi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(panelLeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(cboGioiTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(btnCapNhat, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        // ===== PANEL PHẢI: ĐỔI MẬT KHẨU =====
        panelRight.setBorder(javax.swing.BorderFactory.createTitledBorder(
            javax.swing.BorderFactory.createEtchedBorder(),
            "Đổi mật khẩu",
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
            javax.swing.border.TitledBorder.DEFAULT_POSITION,
            new java.awt.Font("Segoe UI", 1, 14)));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 2, 11));
        jLabel9.setText("Vui lòng nhập đầy đủ thông tin để đổi mật khẩu");

        jLabel10.setText("Mật khẩu cũ:");
        jLabel11.setText("Mật khẩu mới:");
        jLabel12.setText("Xác nhận MK:");

        btnDoiMatKhau.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnDoiMatKhau.setText("Đổi mật khẩu");
        btnDoiMatKhau.setBackground(new java.awt.Color(30, 144, 255));
        btnDoiMatKhau.setForeground(Color.WHITE);
        btnDoiMatKhau.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDoiMatKhauActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelRightLayout = new javax.swing.GroupLayout(panelRight);
        panelRight.setLayout(panelRightLayout);
        panelRightLayout.setHorizontalGroup(
            panelRightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRightLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelRightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addGroup(panelRightLayout.createSequentialGroup()
                        .addGroup(panelRightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel10)
                            .addComponent(jLabel11)
                            .addComponent(jLabel12))
                        .addGap(18, 18, 18)
                        .addGroup(panelRightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtMatKhauCu, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtMatKhauMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtXacNhanMK, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDoiMatKhau, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        panelRightLayout.setVerticalGroup(
            panelRightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRightLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel9)
                .addGap(30, 30, 30)
                .addGroup(panelRightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtMatKhauCu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(panelRightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txtMatKhauMoi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(panelRightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(txtXacNhanMK, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addComponent(btnDoiMatKhau, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        // ===== MAIN LAYOUT =====
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 840, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(panelLeft, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(panelRight, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelLeft, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelRight, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
        );
    }// </editor-fold>                        

    /**
     * Load thông tin khách hàng hiện tại
     */
    private void loadCustomerInfo() {
        try {
            String username = sessionManager.getCurrentUsername();
            
            if (username == null || username.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Không tìm thấy thông tin đăng nhập!", 
                    "Lỗi", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Tìm customer theo username
            currentCustomer = customerService.findCustomerByUsername(username);
            
            if (currentCustomer == null) {
                JOptionPane.showMessageDialog(this, 
                    "Không tìm thấy thông tin khách hàng!", 
                    "Lỗi", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Đổ dữ liệu vào form
            txtMaKH.setText(currentCustomer.getCustomerId());
            txtUsername.setText(currentCustomer.getUsername() != null ? currentCustomer.getUsername() : "");
            txtHoTen.setText(currentCustomer.getFullName());
            txtSDT.setText(currentCustomer.getPhone());
            txtEmail.setText(currentCustomer.getEmail() != null ? currentCustomer.getEmail() : "");
            txtDiaChi.setText(currentCustomer.getAddress() != null ? currentCustomer.getAddress() : "");
            cboGioiTinh.setSelectedItem(currentCustomer.getGender());
            
            System.out.println("✅ Đã load thông tin: " + currentCustomer.getFullName());
            
        } catch (Exception e) {
            System.err.println("Lỗi load thông tin: " + e.getMessage());
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Lỗi khi load thông tin: " + e.getMessage(), 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Cập nhật thông tin
     */
    private void btnCapNhatActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (currentCustomer == null) {
                JOptionPane.showMessageDialog(this, 
                    "Không tìm thấy thông tin khách hàng!", 
                    "Lỗi", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Validate
            String hoTen = txtHoTen.getText().trim();
            String sdt = txtSDT.getText().trim();
            
            if (hoTen.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Vui lòng nhập họ tên!", 
                    "Thiếu thông tin", 
                    JOptionPane.WARNING_MESSAGE);
                txtHoTen.requestFocus();
                return;
            }
            
            if (sdt.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Vui lòng nhập số điện thoại!", 
                    "Thiếu thông tin", 
                    JOptionPane.WARNING_MESSAGE);
                txtSDT.requestFocus();
                return;
            }
            
            // Xác nhận
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Bạn có chắc muốn cập nhật thông tin?", 
                "Xác nhận", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
            
            // Update customer
            currentCustomer.setFullName(hoTen);
            currentCustomer.setPhone(sdt);
            currentCustomer.setEmail(txtEmail.getText().trim());
            currentCustomer.setAddress(txtDiaChi.getText().trim());
            currentCustomer.setGender(cboGioiTinh.getSelectedItem().toString());
            
            // Save
            boolean success = customerService.updateCustomer(
                currentCustomer.getCustomerId(), 
                currentCustomer);
            
            if (success) {
                JOptionPane.showMessageDialog(this, 
                    "Cập nhật thông tin thành công!", 
                    "Thành công", 
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Cập nhật thông tin thất bại!", 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            System.err.println("Lỗi cập nhật: " + e.getMessage());
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Lỗi: " + e.getMessage(), 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Đổi mật khẩu
     */
    private void btnDoiMatKhauActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (currentCustomer == null) {
                JOptionPane.showMessageDialog(this, 
                    "Không tìm thấy thông tin khách hàng!", 
                    "Lỗi", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String matKhauCu = new String(txtMatKhauCu.getPassword()).trim();
            String matKhauMoi = new String(txtMatKhauMoi.getPassword()).trim();
            String xacNhan = new String(txtXacNhanMK.getPassword()).trim();
            
            // Validate
            if (matKhauCu.isEmpty() || matKhauMoi.isEmpty() || xacNhan.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Vui lòng nhập đầy đủ thông tin!", 
                    "Thiếu thông tin", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Kiểm tra mật khẩu cũ
            if (!matKhauCu.equals(currentCustomer.getPassword())) {
                JOptionPane.showMessageDialog(this, 
                    "Mật khẩu cũ không đúng!", 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE);
                txtMatKhauCu.setText("");
                txtMatKhauCu.requestFocus();
                return;
            }
            
            // Kiểm tra mật khẩu mới khớp
            if (!matKhauMoi.equals(xacNhan)) {
                JOptionPane.showMessageDialog(this, 
                    "Mật khẩu mới và xác nhận không khớp!", 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE);
                txtXacNhanMK.setText("");
                txtXacNhanMK.requestFocus();
                return;
            }
            
            // Kiểm tra mật khẩu mới phải khác cũ
            if (matKhauMoi.equals(matKhauCu)) {
                JOptionPane.showMessageDialog(this, 
                    "Mật khẩu mới phải khác mật khẩu cũ!", 
                    "Cảnh báo", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Xác nhận
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Bạn có chắc muốn đổi mật khẩu?", 
                "Xác nhận", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
            
            // Update password
            currentCustomer.setPassword(matKhauMoi);
            
            boolean success = customerService.updateCustomer(
                currentCustomer.getCustomerId(), 
                currentCustomer);
            
            if (success) {
                JOptionPane.showMessageDialog(this, 
                    "Đổi mật khẩu thành công!\n\n" +
                    "Vui lòng đăng nhập lại với mật khẩu mới.", 
                    "Thành công", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                // Clear password fields
                txtMatKhauCu.setText("");
                txtMatKhauMoi.setText("");
                txtXacNhanMK.setText("");
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Đổi mật khẩu thất bại!", 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            System.err.println("Lỗi đổi mật khẩu: " + e.getMessage());
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Lỗi: " + e.getMessage(), 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Reload data
     */
    public void reloadData() {
        System.out.println("[Profile] Đang reload...");
        loadCustomerInfo();
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnCapNhat;
    private javax.swing.JButton btnDoiMatKhau;
    private javax.swing.JComboBox<String> cboGioiTinh;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JPanel panelLeft;
    private javax.swing.JPanel panelRight;
    private javax.swing.JTextField txtDiaChi;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtMaKH;
    private javax.swing.JPasswordField txtMatKhauCu;
    private javax.swing.JPasswordField txtMatKhauMoi;
    private javax.swing.JTextField txtSDT;
    private javax.swing.JTextField txtUsername;
    private javax.swing.JPasswordField txtXacNhanMK;
    // End of variables declaration                   
}