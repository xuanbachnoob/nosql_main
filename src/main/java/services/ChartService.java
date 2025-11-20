package services;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

/**
 * Service tạo biểu đồ
 */
public class ChartService {
    
    /**
     * Tạo biểu đồ cột - Doanh thu theo tháng
     */
    public ChartPanel createRevenueBarChart(Map<String, Double> revenueByMonth) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        
        for (Map.Entry<String, Double> entry : revenueByMonth.entrySet()) {
            dataset.addValue(entry.getValue(), "Doanh thu", entry.getKey());
        }
        
        JFreeChart chart = ChartFactory.createBarChart(
            "📊 Doanh thu theo tháng",           // Tiêu đề
            "Tháng",                              // Trục X
            "Doanh thu (VNĐ)",                   // Trục Y
            dataset,                              // Dataset
            PlotOrientation.VERTICAL,             // Hướng
            true,                                 // Legend
            true,                                 // Tooltips
            false                                 // URLs
        );
        
        // Tùy chỉnh màu sắc
        chart.setBackgroundPaint(Color.WHITE);
        chart.getPlot().setBackgroundPaint(new Color(230, 240, 255));
        
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(850, 400));
        
        return chartPanel;
    }
    
    /**
     * Tạo biểu đồ đường - Doanh thu theo tháng
     */
    public ChartPanel createRevenueLineChart(Map<String, Double> revenueByMonth) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        
        for (Map.Entry<String, Double> entry : revenueByMonth.entrySet()) {
            dataset.addValue(entry.getValue(), "Doanh thu", entry.getKey());
        }
        
        JFreeChart chart = ChartFactory.createLineChart(
            "📈 Xu hướng doanh thu theo thời gian",
            "Tháng",
            "Doanh thu (VNĐ)",
            dataset,
            PlotOrientation.VERTICAL,
            true,
            true,
            false
        );
        
        chart.setBackgroundPaint(Color.WHITE);
        chart.getPlot().setBackgroundPaint(new Color(255, 250, 240));
        
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(850, 400));
        
        return chartPanel;
    }
    
    /**
     * Tạo biểu đồ tròn - Booking theo trạng thái
     */
    public ChartPanel createBookingStatusPieChart(Map<String, Long> bookingByStatus) {
        DefaultPieDataset dataset = new DefaultPieDataset();
        
        for (Map.Entry<String, Long> entry : bookingByStatus.entrySet()) {
            if (entry.getValue() > 0) {  // Chỉ add nếu > 0
                dataset.setValue(entry.getKey(), entry.getValue());
            }
        }
        
        JFreeChart chart = ChartFactory.createPieChart(
            "🥧 Phân bố Booking theo trạng thái",
            dataset,
            true,  // Legend
            true,  // Tooltips
            false  // URLs
        );
        
        chart.setBackgroundPaint(Color.WHITE);
        
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(500, 400));
        
        return chartPanel;
    }
    
    /**
     * Tạo biểu đồ cột - Top Tours
     */
    public ChartPanel createTopToursBarChart(java.util.List<Map<String, Object>> topTours) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        
        for (Map<String, Object> tour : topTours) {
            String tourName = (String) tour.get("tourName");
            Integer bookingCount = (Integer) tour.get("bookingCount");
            
            dataset.addValue(bookingCount, "Số lượng đặt", tourName);
        }
        
        JFreeChart chart = ChartFactory.createBarChart(
            "🏆 Top 5 Tour được đặt nhiều nhất",
            "Tour",
            "Số lượng đặt",
            dataset,
            PlotOrientation.VERTICAL,
            true,
            true,
            false
        );
        
        chart.setBackgroundPaint(Color.WHITE);
        chart.getPlot().setBackgroundPaint(new Color(240, 255, 240));
        
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(800, 400));
        
        return chartPanel;
    }
    
    /**
     * Tạo biểu đồ tròn - Customer theo loại
     */
    public ChartPanel createCustomerTypePieChart(Map<String, Long> customerByType) {
        DefaultPieDataset dataset = new DefaultPieDataset();
        
        for (Map.Entry<String, Long> entry : customerByType.entrySet()) {
            if (entry.getValue() > 0) {  // Chỉ add nếu > 0
                dataset.setValue(entry.getKey(), entry.getValue());
            }
        }
        
        JFreeChart chart = ChartFactory.createPieChart(
            "👥 Phân loại Khách hàng",
            dataset,
            true,
            true,
            false
        );
        
        chart.setBackgroundPaint(Color.WHITE);
        
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(500, 400));
        
        return chartPanel;
    }
}