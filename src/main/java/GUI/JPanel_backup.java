package GUI;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import services.BackupRestoreService;
import java.awt.*;
import java.io.File;

/**
 * Panel Backup & Restore (Đơn giản)
 * 
 * @author xuanbachnoob
 */
public class JPanel_backup extends javax.swing.JPanel {

    private BackupRestoreService backupService;
    
    public JPanel_backup() {
        backupService = new BackupRestoreService();
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtDescription = new javax.swing.JTextField();
        btnBackup = new javax.swing.JButton();
        
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnRestore = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(800, 600));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 20));
        jLabel1.setText("💾 BACKUP & RESTORE DATABASE");

        // ===== PANEL BACKUP =====
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(
            javax.swing.BorderFactory.createEtchedBorder(), 
            "📦 BACKUP DATABASE", 
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
            javax.swing.border.TitledBorder.DEFAULT_POSITION, 
            new java.awt.Font("Segoe UI", 1, 14)));

        jLabel2.setText("Mô tả backup:");
        
        jLabel3.setFont(new java.awt.Font("Segoe UI", 2, 11));
        jLabel3.setText("<html>Backup sẽ tạo file ZIP chứa toàn bộ database.<br>" +
                        "Click button để chọn nơi lưu file.</html>");

        txtDescription.setToolTipText("Nhập mô tả cho backup (tùy chọn)");

        btnBackup.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnBackup.setText("💾 CHỌN THƯ MỤC VÀ BACKUP");
        btnBackup.setBackground(new java.awt.Color(34, 139, 34));
        btnBackup.setForeground(java.awt.Color.BLACK);
        btnBackup.setPreferredSize(new java.awt.Dimension(280, 50));
        btnBackup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackupActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(txtDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnBackup, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addComponent(btnBackup, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        // ===== PANEL RESTORE =====
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(
            javax.swing.BorderFactory.createEtchedBorder(), 
            "RESTORE DATABASE", 
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
            javax.swing.border.TitledBorder.DEFAULT_POSITION, 
            new java.awt.Font("Segoe UI", 1, 14)));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 2, 11));
        jLabel4.setText("<html>Restore sẽ XÓA database hiện tại và thay thế bằng backup.<br>" +
                        "Ứng dụng sẽ KHỞI ĐỘNG LẠI sau khi restore.</html>");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 13));
        jLabel5.setForeground(new java.awt.Color(220, 20, 60));
        jLabel5.setText("CẢNH BÁO: Hành động này không thể hoàn tác!");

        btnRestore.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnRestore.setText("CHỌN FILE VÀ RESTORE");
        btnRestore.setBackground(new java.awt.Color(30, 144, 255));
        btnRestore.setForeground(java.awt.Color.BLACK);
        btnRestore.setPreferredSize(new java.awt.Dimension(280, 50));
        btnRestore.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRestoreActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(btnRestore, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(jLabel5)
                .addGap(25, 25, 25)
                .addComponent(btnRestore, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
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
                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 740, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(50, Short.MAX_VALUE))
        );
    }// </editor-fold>                        

    /**
     * BACKUP - Chọn thư mục và tạo backup
     */
    private void btnBackupActionPerformed(java.awt.event.ActionEvent evt) {
        // Tạo JFileChooser
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn nơi lưu file backup");
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        
        // Filter chỉ hiển thị file .zip
        FileNameExtensionFilter filter = new FileNameExtensionFilter("ZIP Files (*.zip)", "zip");
        fileChooser.setFileFilter(filter);
        
        // Đề xuất tên file
        String defaultFileName = backupService.generateDefaultBackupFileName();
        fileChooser.setSelectedFile(new File(defaultFileName));
        
        // Hiển thị dialog
        int result = fileChooser.showSaveDialog(this);
        
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            String filePath = selectedFile.getAbsolutePath();
            
            // Đảm bảo có đuôi .zip
            if (!filePath.toLowerCase().endsWith(".zip")) {
                filePath += ".zip";
            }
            
            // Xác nhận nếu file đã tồn tại
            File fileToSave = new File(filePath);
            if (fileToSave.exists()) {
                int overwrite = JOptionPane.showConfirmDialog(this, 
                    "File đã tồn tại. Bạn có muốn ghi đè?", 
                    "Xác nhận", 
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
                
                if (overwrite != JOptionPane.YES_OPTION) {
                    return;
                }
            }
            
            // Thực hiện backup
            performBackup(filePath);
        }
    }
    
    /**
     * Thực hiện backup
     */
    private void performBackup(String filePath) {
        btnBackup.setEnabled(false);
        btnBackup.setText("Đang backup...");
        
        SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                String description = txtDescription.getText().trim();
                return backupService.backupDatabase(filePath, description);
            }

            @Override
            protected void done() {
                try {
                    boolean success = get();
                    
                    if (success) {
                        File file = new File(filePath);
                        
                        JOptionPane.showMessageDialog(JPanel_backup.this, 
                            "Backup thành công!\n\n" +
                            "File: " + file.getName() + "\n" +
                            "Kích thước: " + formatFileSize(file.length()) + "\n" +
                            "Vị trí: " + file.getParent(), 
                            "Backup thành công", 
                            JOptionPane.INFORMATION_MESSAGE);
                        
                        txtDescription.setText("");
                    }
                    
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(JPanel_backup.this, 
                        "Lỗi khi backup:\n\n" + e.getMessage(), 
                        "Lỗi", 
                        JOptionPane.ERROR_MESSAGE);
                    e.printStackTrace();
                } finally {
                    btnBackup.setEnabled(true);
                    btnBackup.setText("💾 CHỌN THƯ MỤC VÀ BACKUP");
                }
            }
        };
        
        worker.execute();
    }
    
    /**
     * RESTORE - Chọn file và restore
     */
    private void btnRestoreActionPerformed(java.awt.event.ActionEvent evt) {
        // Hiển thị cảnh báo trước
        int warning = JOptionPane.showConfirmDialog(this, 
            "CẢNH BÁO NGHIÊM TRỌNG ⚠️⚠️⚠️\n\n" +
            "Restore sẽ:\n" +
            "XÓA TOÀN BỘ database hiện tại\n" +
            "Thay thế bằng dữ liệu từ backup\n" +
            "ỨNG DỤNG SẼ KHỞI ĐỘNG LẠI\n\n" +
            "HÀNH ĐỘNG NÀY KHÔNG THỂ HOÀN TÁC!\n\n" +
            "Bạn có chắc muốn tiếp tục?", 
            "Xác nhận Restore", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (warning != JOptionPane.YES_OPTION) {
            return;
        }
        
        // Tạo JFileChooser
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn file backup để restore");
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        
        // Filter chỉ hiển thị file .zip
        FileNameExtensionFilter filter = new FileNameExtensionFilter("ZIP Files (*.zip)", "zip");
        fileChooser.setFileFilter(filter);
        
        // Hiển thị dialog
        int result = fileChooser.showOpenDialog(this);
        
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            
            // Kiểm tra file tồn tại
            if (!selectedFile.exists()) {
                JOptionPane.showMessageDialog(this, 
                    "File không tồn tại!", 
                    "Lỗi", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Hiển thị metadata trước khi restore
            String metadata = backupService.readBackupMetadata(selectedFile.getAbsolutePath());
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Thông tin Backup:\n\n" + metadata + "\n\n" +
                "Bạn có chắc muốn restore backup này?", 
                "Xác nhận lần cuối", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                performRestore(selectedFile.getAbsolutePath());
            }
        }
    }
    
    /**
     * Thực hiện restore
     */
    private void performRestore(String filePath) {
        btnRestore.setEnabled(false);
        btnRestore.setText("Đang restore...");
        
        SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return backupService.restoreDatabase(filePath);
            }

            @Override
            protected void done() {
                try {
                    boolean success = get();
                    
                    if (success) {
                        JOptionPane.showMessageDialog(JPanel_backup.this, 
                            "Restore thành công!\n\n" +
                            "ỨNG DỤNG SẼ ĐÓNG.\n\n" +
                            "VUI LÒNG KHỞI ĐỘNG LẠI ỨNG DỤNG!", 
                            "Restore thành công", 
                            JOptionPane.INFORMATION_MESSAGE);
                        
                        // Đóng ứng dụng
                        System.exit(0);
                    }
                    
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(JPanel_backup.this, 
                        "Lỗi khi restore:\n\n" + e.getMessage(), 
                        "Lỗi", 
                        JOptionPane.ERROR_MESSAGE);
                    e.printStackTrace();
                } finally {
                    btnRestore.setEnabled(true);
                    btnRestore.setText("CHỌN FILE VÀ RESTORE");
                }
            }
        };
        
        worker.execute();
    }
    
    /**
     * Format file size
     */
    private String formatFileSize(long size) {
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.2f KB", size / 1024.0);
        } else {
            return String.format("%.2f MB", size / (1024.0 * 1024.0));
        }
    }
    
    /**
     * Reload data
     */
    public void reloadData() {
        System.out.println("[Backup/Restore] Panel hiển thị");
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnBackup;
    private javax.swing.JButton btnRestore;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextField txtDescription;
    // End of variables declaration                   
}