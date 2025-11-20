package GUI;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import services.ExportImportService;
import java.awt.*;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Panel Export & Import dữ liệu
 * 
 * @author xuanbachnoob
 */
public class JPanel_exportimport extends javax.swing.JPanel {

    private ExportImportService exportImportService;
    private SimpleDateFormat dateFormat;
    
    public JPanel_exportimport() {
        exportImportService = new ExportImportService();
        dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
        
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        
        // Panel Export
        panelExport = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        btnExportTours = new javax.swing.JButton();
        btnExportCustomers = new javax.swing.JButton();
        btnExportBookings = new javax.swing.JButton();
        
        // Panel Import
        panelImport = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        btnImportTours = new javax.swing.JButton();
        btnImportCustomers = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(900, 600));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 20));
        jLabel1.setText("📊 EXPORT & IMPORT DỮ LIỆU");

        // ===== PANEL EXPORT =====
        panelExport.setBorder(javax.swing.BorderFactory.createTitledBorder(
            javax.swing.BorderFactory.createEtchedBorder(),
            "📥 EXPORT DỮ LIỆU RA EXCEL",
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
            javax.swing.border.TitledBorder.DEFAULT_POSITION,
            new java.awt.Font("Segoe UI", 1, 14)));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 2, 12));
        jLabel2.setText("<html>Xuất dữ liệu ra file Excel (.xlsx) để xem, chỉnh sửa, hoặc chia sẻ.</html>");

        btnExportTours.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnExportTours.setText("📥 Export Tours");
        btnExportTours.setBackground(new java.awt.Color(100, 149, 237));
        btnExportTours.setForeground(Color.WHITE);
        btnExportTours.setPreferredSize(new java.awt.Dimension(200, 45));
        btnExportTours.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportToursActionPerformed(evt);
            }
        });

        btnExportCustomers.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnExportCustomers.setText("📥 Export Customers");
        btnExportCustomers.setBackground(new java.awt.Color(50, 205, 50));
        btnExportCustomers.setForeground(Color.WHITE);
        btnExportCustomers.setPreferredSize(new java.awt.Dimension(200, 45));
        btnExportCustomers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportCustomersActionPerformed(evt);
            }
        });

        btnExportBookings.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnExportBookings.setText("📥 Export Bookings");
        btnExportBookings.setBackground(new java.awt.Color(255, 140, 0));
        btnExportBookings.setForeground(Color.WHITE);
        btnExportBookings.setPreferredSize(new java.awt.Dimension(200, 45));
        btnExportBookings.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportBookingsActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelExportLayout = new javax.swing.GroupLayout(panelExport);
        panelExport.setLayout(panelExportLayout);
        panelExportLayout.setHorizontalGroup(
            panelExportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelExportLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(panelExportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelExportLayout.createSequentialGroup()
                        .addComponent(btnExportTours, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(btnExportCustomers, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(btnExportBookings, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        panelExportLayout.setVerticalGroup(
            panelExportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelExportLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addGroup(panelExportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnExportTours, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExportCustomers, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExportBookings, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        // ===== PANEL IMPORT =====
        panelImport.setBorder(javax.swing.BorderFactory.createTitledBorder(
            javax.swing.BorderFactory.createEtchedBorder(),
            "📤 IMPORT DỮ LIỆU TỪ EXCEL",
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
            javax.swing.border.TitledBorder.DEFAULT_POSITION,
            new java.awt.Font("Segoe UI", 1, 14)));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 2, 12));
        jLabel3.setText("<html>Nhập dữ liệu từ file Excel (.xlsx) vào database.<br>⚠️ Lưu ý: Dữ liệu trùng ID sẽ bị bỏ qua.</html>");

        btnImportTours.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnImportTours.setText("📤 Import Tours");
        btnImportTours.setBackground(new java.awt.Color(147, 112, 219));
        btnImportTours.setForeground(Color.WHITE);
        btnImportTours.setPreferredSize(new java.awt.Dimension(200, 45));
        btnImportTours.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImportToursActionPerformed(evt);
            }
        });

        btnImportCustomers.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnImportCustomers.setText("📤 Import Customers");
        btnImportCustomers.setBackground(new java.awt.Color(220, 20, 60));
        btnImportCustomers.setForeground(Color.WHITE);
        btnImportCustomers.setPreferredSize(new java.awt.Dimension(200, 45));
        btnImportCustomers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImportCustomersActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelImportLayout = new javax.swing.GroupLayout(panelImport);
        panelImport.setLayout(panelImportLayout);
        panelImportLayout.setHorizontalGroup(
            panelImportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelImportLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(panelImportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelImportLayout.createSequentialGroup()
                        .addComponent(btnImportTours, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(btnImportCustomers, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        panelImportLayout.setVerticalGroup(
            panelImportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelImportLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addGroup(panelImportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnImportTours, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnImportCustomers, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 840, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelExport, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelImport, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                .addComponent(panelExport, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(panelImport, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(50, Short.MAX_VALUE))
        );
    }// </editor-fold>                        

    /**
     * Export Tours
     */
    private void btnExportToursActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn nơi lưu file Tours");
        
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Excel Files (*.xlsx)", "xlsx");
        fileChooser.setFileFilter(filter);
        
        String defaultFileName = "tours_" + dateFormat.format(new Date()) + ".xlsx";
        fileChooser.setSelectedFile(new File(defaultFileName));
        
        int result = fileChooser.showSaveDialog(this);
        
        if (result == JFileChooser.APPROVE_OPTION) {
            String filePath = fileChooser.getSelectedFile().getAbsolutePath();
            
            if (!filePath.toLowerCase().endsWith(".xlsx")) {
                filePath += ".xlsx";
            }
            
            btnExportTours.setEnabled(false);
            btnExportTours.setText("⏳ Đang export...");
            
            SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
                @Override
                protected Boolean doInBackground() throws Exception {
                    return exportImportService.exportTours(filePath);
                }

                @Override
                protected void done() {
                    try {
                        boolean success = get();
                        
                        if (success) {
                            JOptionPane.showMessageDialog(JPanel_exportimport.this, 
                                "✅ Export Tours thành công!\n\n" +
                                "📁 File: " + filePath, 
                                "Thành công", 
                                JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(JPanel_exportimport.this, 
                                "❌ Export thất bại!", 
                                "Lỗi", 
                                JOptionPane.ERROR_MESSAGE);
                        }
                        
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(JPanel_exportimport.this, 
                            "❌ Lỗi: " + e.getMessage(), 
                            "Lỗi", 
                            JOptionPane.ERROR_MESSAGE);
                    } finally {
                        btnExportTours.setEnabled(true);
                        btnExportTours.setText("📥 Export Tours");
                    }
                }
            };
            
            worker.execute();
        }
    }

    /**
     * Export Customers
     */
    private void btnExportCustomersActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn nơi lưu file Customers");
        
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Excel Files (*.xlsx)", "xlsx");
        fileChooser.setFileFilter(filter);
        
        String defaultFileName = "customers_" + dateFormat.format(new Date()) + ".xlsx";
        fileChooser.setSelectedFile(new File(defaultFileName));
        
        int result = fileChooser.showSaveDialog(this);
        
        if (result == JFileChooser.APPROVE_OPTION) {
            String filePath = fileChooser.getSelectedFile().getAbsolutePath();
            
            if (!filePath.toLowerCase().endsWith(".xlsx")) {
                filePath += ".xlsx";
            }
            
            btnExportCustomers.setEnabled(false);
            btnExportCustomers.setText("⏳ Đang export...");
            
            SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
                @Override
                protected Boolean doInBackground() throws Exception {
                    return exportImportService.exportCustomers(filePath);
                }

                @Override
                protected void done() {
                    try {
                        boolean success = get();
                        
                        if (success) {
                            JOptionPane.showMessageDialog(JPanel_exportimport.this, 
                                "✅ Export Customers thành công!\n\n" +
                                "📁 File: " + filePath, 
                                "Thành công", 
                                JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(JPanel_exportimport.this, 
                                "❌ Export thất bại!", 
                                "Lỗi", 
                                JOptionPane.ERROR_MESSAGE);
                        }
                        
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(JPanel_exportimport.this, 
                            "❌ Lỗi: " + e.getMessage(), 
                            "Lỗi", 
                            JOptionPane.ERROR_MESSAGE);
                    } finally {
                        btnExportCustomers.setEnabled(true);
                        btnExportCustomers.setText("📥 Export Customers");
                    }
                }
            };
            
            worker.execute();
        }
    }

    /**
     * Export Bookings
     */
    private void btnExportBookingsActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn nơi lưu file Bookings");
        
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Excel Files (*.xlsx)", "xlsx");
        fileChooser.setFileFilter(filter);
        
        String defaultFileName = "bookings_" + dateFormat.format(new Date()) + ".xlsx";
        fileChooser.setSelectedFile(new File(defaultFileName));
        
        int result = fileChooser.showSaveDialog(this);
        
        if (result == JFileChooser.APPROVE_OPTION) {
            String filePath = fileChooser.getSelectedFile().getAbsolutePath();
            
            if (!filePath.toLowerCase().endsWith(".xlsx")) {
                filePath += ".xlsx";
            }
            
            btnExportBookings.setEnabled(false);
            btnExportBookings.setText("⏳ Đang export...");
            
            SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
                @Override
                protected Boolean doInBackground() throws Exception {
                    return exportImportService.exportBookings(filePath);
                }

                @Override
                protected void done() {
                    try {
                        boolean success = get();
                        
                        if (success) {
                            JOptionPane.showMessageDialog(JPanel_exportimport.this, 
                                "✅ Export Bookings thành công!\n\n" +
                                "📁 File: " + filePath, 
                                "Thành công", 
                                JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(JPanel_exportimport.this, 
                                "❌ Export thất bại!", 
                                "Lỗi", 
                                JOptionPane.ERROR_MESSAGE);
                        }
                        
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(JPanel_exportimport.this, 
                            "❌ Lỗi: " + e.getMessage(), 
                            "Lỗi", 
                            JOptionPane.ERROR_MESSAGE);
                    } finally {
                        btnExportBookings.setEnabled(true);
                        btnExportBookings.setText("📥 Export Bookings");
                    }
                }
            };
            
            worker.execute();
        }
    }

    /**
     * Import Tours
     */
    private void btnImportToursActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn file Tours để import");
        
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Excel Files (*.xlsx)", "xlsx");
        fileChooser.setFileFilter(filter);
        
        int result = fileChooser.showOpenDialog(this);
        
        if (result == JFileChooser.APPROVE_OPTION) {
            String filePath = fileChooser.getSelectedFile().getAbsolutePath();
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                "⚠️ Import Tours từ file:\n\n" +
                filePath + "\n\n" +
                "Dữ liệu trùng ID sẽ bị bỏ qua.\n" +
                "Bạn có chắc muốn tiếp tục?", 
                "Xác nhận Import", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
            
            btnImportTours.setEnabled(false);
            btnImportTours.setText("⏳ Đang import...");
            
            SwingWorker<Integer, Void> worker = new SwingWorker<Integer, Void>() {
                @Override
                protected Integer doInBackground() throws Exception {
                    return exportImportService.importTours(filePath);
                }

                @Override
                protected void done() {
                    try {
                        int count = get();
                        
                        JOptionPane.showMessageDialog(JPanel_exportimport.this, 
                            "✅ Import thành công " + count + " tours!", 
                            "Thành công", 
                            JOptionPane.INFORMATION_MESSAGE);
                        
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(JPanel_exportimport.this, 
                            "❌ Lỗi: " + e.getMessage(), 
                            "Lỗi", 
                            JOptionPane.ERROR_MESSAGE);
                    } finally {
                        btnImportTours.setEnabled(true);
                        btnImportTours.setText("📤 Import Tours");
                    }
                }
            };
            
            worker.execute();
        }
    }

    /**
     * Import Customers
     */
    private void btnImportCustomersActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn file Customers để import");
        
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Excel Files (*.xlsx)", "xlsx");
        fileChooser.setFileFilter(filter);
        
        int result = fileChooser.showOpenDialog(this);
        
        if (result == JFileChooser.APPROVE_OPTION) {
            String filePath = fileChooser.getSelectedFile().getAbsolutePath();
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                "⚠️ Import Customers từ file:\n\n" +
                filePath + "\n\n" +
                "Dữ liệu trùng ID sẽ bị bỏ qua.\n" +
                "Mật khẩu mặc định: 123456\n\n" +
                "Bạn có chắc muốn tiếp tục?", 
                "Xác nhận Import", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
            
            btnImportCustomers.setEnabled(false);
            btnImportCustomers.setText("⏳ Đang import...");
            
            SwingWorker<Integer, Void> worker = new SwingWorker<Integer, Void>() {
                @Override
                protected Integer doInBackground() throws Exception {
                    return exportImportService.importCustomers(filePath);
                }

                @Override
                protected void done() {
                    try {
                        int count = get();
                        
                        JOptionPane.showMessageDialog(JPanel_exportimport.this, 
                            "✅ Import thành công " + count + " customers!", 
                            "Thành công", 
                            JOptionPane.INFORMATION_MESSAGE);
                        
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(JPanel_exportimport.this, 
                            "❌ Lỗi: " + e.getMessage(), 
                            "Lỗi", 
                            JOptionPane.ERROR_MESSAGE);
                    } finally {
                        btnImportCustomers.setEnabled(true);
                        btnImportCustomers.setText("📤 Import Customers");
                    }
                }
            };
            
            worker.execute();
        }
    }

    /**
     * Reload data
     */
    public void reloadData() {
        System.out.println("🔄 [Export/Import] Panel hiển thị");
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnExportBookings;
    private javax.swing.JButton btnExportCustomers;
    private javax.swing.JButton btnExportTours;
    private javax.swing.JButton btnImportCustomers;
    private javax.swing.JButton btnImportTours;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JPanel panelExport;
    private javax.swing.JPanel panelImport;
    // End of variables declaration                   
}