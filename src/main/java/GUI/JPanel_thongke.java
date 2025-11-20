package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import services.StatisticsService;
import java.awt.*;
import java.text.NumberFormat;
import java.util.*;
import java.util.List;

/**
 * Panel Thống kê Doanh thu (Đơn giản)
 * 
 * @author xuanbachnoob
 */
public class JPanel_thongke extends javax.swing.JPanel {

    private StatisticsService statsService;
    private NumberFormat currencyFormat;
    
    public JPanel_thongke() {
        statsService = new StatisticsService();
        currencyFormat = NumberFormat.getInstance(new Locale("vi", "VN"));
        
        initComponents();
        loadStatistics();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        
        // Summary panel (CHỈ 2 CARDS)
        summaryPanel = new javax.swing.JPanel();
        
        // Card 1: Tổng doanh thu
        cardTotalRevenue = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        lblTotalRevenue = new javax.swing.JLabel();
        
        // Card 2: Tổng booking
        cardTotalBookings = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        lblTotalBookings = new javax.swing.JLabel();
        
        // ❌ BỎ CARD 3: Doanh thu trung bình
        
        // Top tours panel
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTopTours = new javax.swing.JTable();
        
        btnRefresh = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 20));
        jLabel1.setText("THỐNG KÊ DOANH THU");

        // ===== SUMMARY CARDS (2 CARDS) =====
        summaryPanel.setLayout(new GridLayout(1, 2, 20, 0));  // ✅ 2 cột thay vì 3
        
        // Card 1: Tổng doanh thu
        cardTotalRevenue.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        cardTotalRevenue.setBackground(new java.awt.Color(34, 139, 34));
        
        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 16));
        jLabel2.setForeground(Color.WHITE);
        jLabel2.setText("Tổng Doanh thu");
        
        lblTotalRevenue.setFont(new java.awt.Font("Segoe UI", 1, 32));
        lblTotalRevenue.setForeground(Color.YELLOW);
        lblTotalRevenue.setText("0 VNĐ");

        javax.swing.GroupLayout cardTotalRevenueLayout = new javax.swing.GroupLayout(cardTotalRevenue);
        cardTotalRevenue.setLayout(cardTotalRevenueLayout);
        cardTotalRevenueLayout.setHorizontalGroup(
            cardTotalRevenueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
            .addComponent(jLabel2)
            .addComponent(lblTotalRevenue)
        );
        cardTotalRevenueLayout.setVerticalGroup(
            cardTotalRevenueLayout.createSequentialGroup()
            .addGap(25, 25, 25)
            .addComponent(jLabel2)
            .addGap(20, 20, 20)
            .addComponent(lblTotalRevenue)
            .addGap(25, 25, 25)
        );

        // Card 2: Tổng booking
        cardTotalBookings.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        cardTotalBookings.setBackground(new java.awt.Color(30, 144, 255));
        
        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 16));
        jLabel3.setForeground(Color.WHITE);
        jLabel3.setText("Tổng Booking");
        
        lblTotalBookings.setFont(new java.awt.Font("Segoe UI", 1, 32));
        lblTotalBookings.setForeground(Color.WHITE);
        lblTotalBookings.setText("0");

        javax.swing.GroupLayout cardTotalBookingsLayout = new javax.swing.GroupLayout(cardTotalBookings);
        cardTotalBookings.setLayout(cardTotalBookingsLayout);
        cardTotalBookingsLayout.setHorizontalGroup(
            cardTotalBookingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
            .addComponent(jLabel3)
            .addComponent(lblTotalBookings)
        );
        cardTotalBookingsLayout.setVerticalGroup(
            cardTotalBookingsLayout.createSequentialGroup()
            .addGap(25, 25, 25)
            .addComponent(jLabel3)
            .addGap(20, 20, 20)
            .addComponent(lblTotalBookings)
            .addGap(25, 25, 25)
        );

        // Add cards to summary (CHỈ 2 CARDS)
        summaryPanel.add(cardTotalRevenue);
        summaryPanel.add(cardTotalBookings);
        
        // Top tours table
        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel5.setText("Top 5 Tour có doanh thu cao nhất:");
        
        tblTopTours.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "Mã Tour", "Tên Tour", "Số lượng đặt", "Doanh thu"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblTopTours.setFont(new java.awt.Font("Segoe UI", 0, 13));
        tblTopTours.setRowHeight(25);
        jScrollPane1.setViewportView(tblTopTours);

        // Button Refresh
        btnRefresh.setFont(new java.awt.Font("Segoe UI", 1, 12));
        btnRefresh.setText("Làm mới");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });

        // ===== MAIN LAYOUT =====
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 500, Short.MAX_VALUE)
                        .addComponent(btnRefresh))
                    .addComponent(summaryPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 840, Short.MAX_VALUE)
                    .addComponent(jLabel5)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 840, Short.MAX_VALUE))
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(btnRefresh))
                .addGap(25, 25, 25)
                .addComponent(summaryPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jLabel5)
                .addGap(10, 10, 10)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 350, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );
    }// </editor-fold>                        

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {
        loadStatistics();
        JOptionPane.showMessageDialog(this, 
            "Đã làm mới thống kê!", 
            "Thông báo", 
            JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Load tất cả thống kê
     */
    private void loadStatistics() {
        System.out.println("Đang load thống kê...");
        
        try {
            // Load tổng doanh thu
            double totalRevenue = statsService.getTotalRevenue();
            lblTotalRevenue.setText(formatCurrency(totalRevenue));
            
            // Load tổng booking
            long totalBookings = statsService.getTotalBookings();
            lblTotalBookings.setText(String.valueOf(totalBookings));
            
            // Load top tours
            loadTopTours();
            
            System.out.println("Load thống kê xong!");
            
        } catch (Exception e) {
            System.err.println("Lỗi load thống kê: " + e.getMessage());
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Lỗi khi load thống kê: " + e.getMessage(), 
                "Lỗi", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Load top tours theo doanh thu
     */
    private void loadTopTours() {
        DefaultTableModel model = (DefaultTableModel) tblTopTours.getModel();
        model.setRowCount(0);
        
        try {
            List<Map<String, Object>> topTours = statsService.getTopTours(5);
            
            for (Map<String, Object> tour : topTours) {
                Object[] row = {
                    tour.get("tourId"),
                    tour.get("tourName"),
                    tour.get("bookingCount"),
                    formatCurrency((Double) tour.get("revenue"))
                };
                model.addRow(row);
            }
            
            System.out.println("Đã load " + topTours.size() + " top tours");
            
        } catch (Exception e) {
            System.err.println("Lỗi load top tours: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Format tiền tệ
     */
    private String formatCurrency(double amount) {
        return currencyFormat.format(amount) + " VNĐ";
    }

    /**
     * Reload data
     */
    public void reloadData() {
        System.out.println("[Thống kê] Đang reload...");
        loadStatistics();
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnRefresh;
    private javax.swing.JPanel cardTotalBookings;
    private javax.swing.JPanel cardTotalRevenue;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTotalBookings;
    private javax.swing.JLabel lblTotalRevenue;
    private javax.swing.JPanel summaryPanel;
    private javax.swing.JTable tblTopTours;
    // End of variables declaration                   
}