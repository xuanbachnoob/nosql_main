package services;

import database.HyperGraphDBManager;
import models.*;
import org.hypergraphdb.*;
import org.hypergraphdb.HGQuery.hg;

import java.util.*;
import java.util.stream.Collectors;
import java.text.SimpleDateFormat;

/**
 * Service thống kê doanh thu
 * 
 * @author xuanbachnoob
 */
public class StatisticsService {
    
    private HyperGraphDBManager dbManager;
    private HyperGraph graph;
    
    private TourService tourService;
    private HotelService hotelService;
    private VehicleService vehicleService;
    private CustomerService customerService;
    private BookingService bookingService;
    
    public StatisticsService() {
        this.dbManager = HyperGraphDBManager.getInstance();
        this.graph = dbManager.getGraph();
        
        this.tourService = new TourService();
        this.hotelService = new HotelService();
        this.vehicleService = new VehicleService();
        this.customerService = new CustomerService();
        this.bookingService = new BookingService();
    }
    
    /**
     * Tổng số Tour
     */
    public long getTotalTours() {
        try {
            return tourService.countTours();
        } catch (Exception e) {
            System.err.println("❌ Lỗi đếm tours: " + e.getMessage());
            return 0;
        }
    }
    
    /**
     * Tổng số Khách sạn
     */
    public long getTotalHotels() {
        try {
            return hotelService.countHotels();
        } catch (Exception e) {
            System.err.println("❌ Lỗi đếm hotels: " + e.getMessage());
            return 0;
        }
    }
    
    /**
     * Tổng số Xe
     */
    public long getTotalVehicles() {
        try {
            return vehicleService.countVehicles();
        } catch (Exception e) {
            System.err.println("❌ Lỗi đếm vehicles: " + e.getMessage());
            return 0;
        }
    }
    
    /**
     * Tổng số Customer
     */
    public long getTotalCustomers() {
        try {
            return customerService.countCustomers();
        } catch (Exception e) {
            System.err.println("❌ Lỗi đếm customers: " + e.getMessage());
            return 0;
        }
    }
    
    /**
     * Tổng số Booking
     */
    public long getTotalBookings() {
        try {
            return bookingService.countBookings();
        } catch (Exception e) {
            System.err.println("❌ Lỗi đếm bookings: " + e.getMessage());
            return 0;
        }
    }
    
    /**
     * Tổng doanh thu (chỉ tính CONFIRMED và COMPLETED)
     */
    public double getTotalRevenue() {
        try {
            List<BookingLink> allBookings = bookingService.getAllBookings();
            double total = 0;
            
            for (BookingLink booking : allBookings) {
                // Chỉ tính các booking đã xác nhận hoặc hoàn thành
                String status = booking.getStatus();
                if ("Đã xác nhận".equals(status) || 
                    "Hoàn thành".equals(status) ||
                    "CONFIRMED".equals(status) ||
                    "COMPLETED".equals(status)) {
                    total += booking.getTotalAmount();
                }
            }
            
            System.out.println("Tổng doanh thu: " + total + " VNĐ");
            return total;
            
        } catch (Exception e) {
            System.err.println("Lỗi tính doanh thu: " + e.getMessage());
            e.printStackTrace();
            return 0;
        }
    }
    
    /**
     * Đếm booking theo trạng thái
     */
    public Map<String, Long> getBookingsByStatus() {
        Map<String, Long> result = new LinkedHashMap<>();
        
        try {
            List<BookingLink> allBookings = bookingService.getAllBookings();
            
            // Khởi tạo với 0
            result.put("Chờ xác nhận", 0L);
            result.put("Xác nhận", 0L);
            result.put("Hủy", 0L);
            result.put("Hoàn thành", 0L);
            result.put("ON_HOLD", 0L);
            
            // Đếm
            for (BookingLink booking : allBookings) {
                String status = booking.getStatus();
                if (status != null) {
                    result.put(status, result.getOrDefault(status, 0L) + 1);
                }
            }
            
            System.out.println("Bookings theo status: " + result);
            
        } catch (Exception e) {
            System.err.println("Lỗi thống kê booking: " + e.getMessage());
            e.printStackTrace();
        }
        
        return result;
    }
    
    /**
     * Top 5 Tour có doanh thu cao nhất
     */
    public List<Map<String, Object>> getTopTours(int limit) {
        List<Map<String, Object>> result = new ArrayList<>();
        
        try {
            List<BookingLink> allBookings = bookingService.getAllBookings();
            
            Map<String, Integer> tourBookingCount = new HashMap<>();
            Map<String, Double> tourRevenue = new HashMap<>();
            
            for (BookingLink booking : allBookings) {
                // Dùng phương thức getTourHandle() để lấy ID của Tour
                String tourId = (booking.getTourHandle() != null) ? 
                                 tourService.getTourIdByHandle(booking.getTourHandle()) : null; 
                
                if (tourId == null) continue; // Bỏ qua nếu không lấy được ID
                
                // Đếm số lượng booking
                tourBookingCount.put(tourId, 
                    tourBookingCount.getOrDefault(tourId, 0) + 1);
                
                // Tính doanh thu cho các booking đã xác nhận
                String status = booking.getStatus();
                if ("Đã xác nhận".equals(status) || 
                    "Hoàn thành".equals(status) ||
                    "CONFIRMED".equals(status) ||
                    "COMPLETED".equals(status)) {
                    tourRevenue.put(tourId, 
                        tourRevenue.getOrDefault(tourId, 0.0) + booking.getTotalAmount());
                }
            }
            
            // Sắp xếp tours theo doanh thu giảm dần
            List<Map.Entry<String, Double>> sortedTours = new ArrayList<>(tourRevenue.entrySet());
            sortedTours.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));
            
            // Lấy top N tours
            int count = 0;
            for (Map.Entry<String, Double> entry : sortedTours) {
                if (count >= limit) break;
                
                String tourId = entry.getKey();
                Double revenue = entry.getValue();
                
                // Lấy thông tin tour
                Tour tour = tourService.findTourById(tourId);
                if (tour != null) {
                    Map<String, Object> tourData = new HashMap<>();
                    tourData.put("tourId", tourId);
                    tourData.put("tourName", tour.getTourName());
                    tourData.put("revenue", revenue);
                    tourData.put("bookingCount", tourBookingCount.getOrDefault(tourId, 0));
                    result.add(tourData);
                    count++;
                }
            }
            
            System.out.println("🏆 Top " + limit + " tours: " + result.size() + " tours");
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi thống kê top tours: " + e.getMessage());
            e.printStackTrace();
        }
        
        return result;
    }
    
    /**
     * Doanh thu theo tháng (12 tháng gần nhất)
     */
    public Map<String, Double> getRevenueByMonth() {
        Map<String, Double> result = new LinkedHashMap<>();
        
        try {
            List<BookingLink> allBookings = bookingService.getAllBookings();
            Calendar cal = Calendar.getInstance();
            SimpleDateFormat monthFormat = new SimpleDateFormat("MM/yyyy");
            
            // Khởi tạo 12 tháng với giá trị 0
            List<String> last12Months = new ArrayList<>();
            for (int i = 11; i >= 0; i--) {
                cal = Calendar.getInstance();
                cal.add(Calendar.MONTH, -i);
                String monthKey = monthFormat.format(cal.getTime());
                last12Months.add(monthKey);
                result.put(monthKey, 0.0);
            }
            
            // Tính doanh thu theo tháng
            for (BookingLink booking : allBookings) {
                if (booking.getBookingDate() != null &&
                    ("Xác nhận".equals(booking.getStatus()) || 
                     "Hoàn thành".equals(booking.getStatus()))) {
                    
                    String monthKey = monthFormat.format(booking.getBookingDate());
                    
                    if (result.containsKey(monthKey)) {
                        result.put(monthKey, 
                            result.get(monthKey) + booking.getTotalAmount());
                    }
                }
            }
            
            System.out.println("📅 Doanh thu 12 tháng: " + result);
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi thống kê doanh thu tháng: " + e.getMessage());
            e.printStackTrace();
        }
        
        return result;
    }
    
    /**
     * Thống kê Customer theo loại
     */
    public Map<String, Long> getCustomersByType() {
        Map<String, Long> result = new LinkedHashMap<>();
        
        try {
            List<Customer> allCustomers = customerService.getAllCustomers();
            
            // Khởi tạo
            result.put("ADMIN", 0L);
            result.put("EMPLOYEE", 0L);
            result.put("CUSTOMER", 0L);
            result.put("GUEST", 0L);
            
            // Đếm
            for (Customer customer : allCustomers) {
                String type = customer.getAccountType();
                if (type != null) {
                    result.put(type, result.getOrDefault(type, 0L) + 1);
                }
            }
            
            System.out.println("👥 Customers theo type: " + result);
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi thống kê customers: " + e.getMessage());
            e.printStackTrace();
        }
        
        return result;
    }
    
    /**
     * Doanh thu theo khoảng thời gian
     */
    public double getRevenueByDateRange(Date startDate, Date endDate) {
        double total = 0;
        
        try {
            List<BookingLink> allBookings = bookingService.getAllBookings();
            
            for (BookingLink booking : allBookings) {
                if (booking.getBookingDate() != null &&
                    ("Xác nhận".equals(booking.getStatus()) || 
                     "Hoàn thành".equals(booking.getStatus()))) {
                    
                    Date bookingDate = booking.getBookingDate();
                    
                    if (!bookingDate.before(startDate) && !bookingDate.after(endDate)) {
                        total += booking.getTotalAmount();
                    }
                }
            }
            
            System.out.println("💰 Doanh thu từ " + startDate + " đến " + endDate + ": " + total);
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi tính doanh thu theo ngày: " + e.getMessage());
            e.printStackTrace();
        }
        
        return total;
    }
    
    /**
     * Doanh thu hôm nay
     */
    public double getTodayRevenue() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        Date startOfDay = cal.getTime();
        
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        Date endOfDay = cal.getTime();
        
        return getRevenueByDateRange(startOfDay, endOfDay);
    }
    
    /**
     * Doanh thu tháng này
     */
    public double getThisMonthRevenue() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        Date startOfMonth = cal.getTime();
        
        cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        Date endOfMonth = cal.getTime();
        
        return getRevenueByDateRange(startOfMonth, endOfMonth);
    }
    
    /**
     * Doanh thu năm nay
     */
    public double getThisYearRevenue() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.MONTH, Calendar.JANUARY);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        Date startOfYear = cal.getTime();
        
        cal = Calendar.getInstance();
        cal.set(Calendar.MONTH, Calendar.DECEMBER);
        cal.set(Calendar.DAY_OF_MONTH, 31);
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        Date endOfYear = cal.getTime();
        
        return getRevenueByDateRange(startOfYear, endOfYear);
    }
}