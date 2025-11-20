package services;

import models.BookingLink;
import database.HyperGraphDBManager;
import org.hypergraphdb.HGHandle;
import org.hypergraphdb.HGQuery.hg;
import org.hypergraphdb.HyperGraph;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import models.Customer;
import models.Tour;
import org.hypergraphdb.HGQuery;
import org.hypergraphdb.HGSearchResult;
/**
 * Service quản lý Booking
 *
 * @author xuanbachnoob
 * @since 2025-11-08
 */
public class BookingService {

    private HyperGraph graph;
    private CustomerService customerService;
    private TourService tourService;

    public BookingService() {
        this.graph = HyperGraphDBManager.getInstance().getGraph();
        this.customerService = new CustomerService();
        this.tourService = new TourService();
    }

    /**
     * Thêm booking mới
     *
     * @param booking Booking cần thêm
     * @return HGHandle nếu thành công, null nếu mã đã tồn tại
     */
    public HGHandle addBooking(BookingLink booking) {
        try {
            // Kiểm tra trùng mã
            BookingLink existing = findBookingById(booking.getBookingId());
            if (existing != null) {
                System.err.println("❌ Mã booking đã tồn tại: " + booking.getBookingId());
                return null;
            }

            HGHandle handle = graph.add(booking);
            System.out.println("✅ Đã thêm booking: " + booking.getBookingId());
            return handle;

        } catch (Exception e) {
            System.err.println("❌ Lỗi khi thêm booking: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Cập nhật booking
     *
     * @param bookingId Mã booking cần cập nhật
     * @param updatedBooking Dữ liệu mới
     * @return true nếu thành công
     */
    public boolean updateBooking(String bookingId, BookingLink updatedBooking) {
        try {
            HGHandle handle = hg.findOne(graph, hg.and(
                    hg.type(BookingLink.class),
                    hg.eq("bookingId", bookingId)
            ));

            if (handle == null) {
                System.err.println("❌ Không tìm thấy booking: " + bookingId);
                return false;
            }

            graph.replace(handle, updatedBooking);
            System.out.println("✅ Đã cập nhật booking: " + bookingId);
            return true;

        } catch (Exception e) {
            System.err.println("❌ Lỗi khi cập nhật booking: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Xóa booking
     *
     * @param bookingId Mã booking cần xóa
     * @return true nếu thành công
     */
    public boolean deleteBooking(String bookingId) {
        try {
            HGHandle handle = hg.findOne(graph, hg.and(
                    hg.type(BookingLink.class),
                    hg.eq("bookingId", bookingId)
            ));

            if (handle == null) {
                System.err.println("❌ Không tìm thấy booking: " + bookingId);
                return false;
            }

            graph.remove(handle);
            System.out.println("✅ Đã xóa booking: " + bookingId);
            return true;

        } catch (Exception e) {
            System.err.println("❌ Lỗi khi xóa booking: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Tìm booking theo ID
     *
     * @param bookingId Mã booking
     * @return Booking hoặc null nếu không tìm thấy
     */
public BookingLink findBookingById(String bookingId) {
    try {
        HGHandle handle = hg.findOne(graph, hg.and(
                hg.type(BookingLink.class),
                hg.eq("bookingId", bookingId)
        ));
        
        if (handle == null) {
            return null;
        }
        
        // ✅ PHẢI DÙNG graph.get() ĐỂ LẤY OBJECT
        return graph.get(handle);
        
    } catch (Exception e) {
        System.err.println("❌ Lỗi khi tìm booking: " + e.getMessage());
        e.printStackTrace();
        return null;
    }
}

    /**
     * Lấy tất cả bookings
     *
     * @return List các booking
     */
    public List<BookingLink> getAllBookings() {
    try {
        List<HGHandle> handles = hg.findAll(graph, hg.type(BookingLink.class));
        List<BookingLink> bookings = new ArrayList<>();
        
        for (HGHandle handle : handles) {
            BookingLink booking = graph.get(handle);  // ✅ DÙNG graph.get()
            if (booking != null) {
                bookings.add(booking);
            }
        }
        
        return bookings;
        
    } catch (Exception e) {
        System.err.println("❌ Lỗi khi lấy danh sách bookings: " + e.getMessage());
        e.printStackTrace();
        return new ArrayList<>();
    }
}

    /**
     * Tìm kiếm booking
     *
     * @param keyword Từ khóa tìm kiếm (mã booking, mã khách hàng, mã tour)
     * @return List các booking tìm thấy
     */
    public List<BookingLink> searchBookings(String keyword) {
        List<BookingLink> result = new ArrayList<>();

        try {
            // Lấy tất cả BookingLinks (Dùng phương pháp SQL-on-NoSQL)
            List<BookingLink> allBookings = getAllBookings();
            String lowerKeyword = keyword.toLowerCase();

            for (BookingLink booking : allBookings) {
                // Lọc trong Java chỉ dựa trên các trường String có thể tìm kiếm được
                if (booking.getBookingId().toLowerCase().contains(lowerKeyword)
                        || (booking.getStatus() != null && booking.getStatus().toLowerCase().contains(lowerKeyword))
                        || (booking.getNotes() != null && booking.getNotes().toLowerCase().contains(lowerKeyword))
                        || (booking.getPaymentMethod() != null && booking.getPaymentMethod().toLowerCase().contains(lowerKeyword))
                        ) {
                    result.add(booking);
                }
            }

            System.out.println("🔍 Tìm thấy " + result.size() + " bookings với từ khóa: " + keyword);

        } catch (Exception e) {
            System.err.println("❌ Lỗi khi tìm kiếm bookings: " + e.getMessage());
            e.printStackTrace();
        }

        return result;
    }

    /**
     * Lấy bookings theo khách hàng
     *
     * @param customerId Mã khách hàng
     * @return List các booking của khách hàng
     */
    public List<BookingLink> getBookingsByCustomer(String customerId) {
    List<BookingLink> result = new ArrayList<>();
    
    try {
        // 1. LẤY HANDLE: Chuyển String ID sang HGHandle (ID đối tượng)
        // (Giả sử customerService có hàm findHandleByCustomerId)
        CustomerService customerService = new CustomerService(); 
        HGHandle customerHandle = customerService.getHandleByCustomerId(customerId);
        
        if (customerHandle == null) {
            System.out.println("⚠️ Không tìm thấy khách hàng với ID: " + customerId);
            return result;
        }
        
        // 2. TRUY VẤN GRAPH (Traversal): Tìm tất cả Link chứa Handle này
        HGQuery<BookingLink> query = HGQuery.make(graph, 
            hg.and(
                hg.type(BookingLink.class),
                hg.incident(customerHandle) // Tìm các Link mà CustomerHandle là một thành phần
            )
        );

        // 3. Thực thi và lặp để lấy kết quả (List)
        HGSearchResult<BookingLink> rs = query.execute();
        try {
             while (rs.hasNext()) {
                result.add(rs.next());
            }
        } finally {
            rs.close(); // Đảm bảo đóng kết quả
        }
        
        System.out.println("📋 Tìm thấy " + result.size() + " bookings của khách hàng: " + customerId);
        return result;
        
    } catch (Exception e) {
        System.err.println("❌ Lỗi khi lấy bookings theo khách hàng: " + e.getMessage());
        e.printStackTrace();
        return new ArrayList<>();
    }
}

    /**
     * Lấy bookings theo tour
     *
     * @param tourId Mã tour
     * @return List các booking của tour
     */
    public List<BookingLink> getBookingsByTour(String tourId) {
    List<BookingLink> result = new ArrayList<>();
    
    try {
        // 1. CHUYỂN STRING ID THÀNH HGHANDLE (ID đối tượng)
        TourService tourService = new TourService(); 
        HGHandle tourHandle = tourService.getHandleByTourId(tourId);
        
        if (tourHandle == null) {
            System.out.println("⚠️ Không tìm thấy Tour với ID: " + tourId);
            return result; 
        }
        
        // 2. TRUY VẤN GRAPH: Tìm tất cả Link thuộc loại BookingLink và chứa Tour Handle này
        HGQuery<BookingLink> query = HGQuery.make(graph, 
            hg.and(
                hg.type(BookingLink.class),
                hg.incident(tourHandle) // Tìm các Link mà TourHandle là một thành phần
            )
        );

        // 3. Thực thi và lặp để lấy kết quả (List)
        HGSearchResult<BookingLink> rs = query.execute();
        try {
             while (rs.hasNext()) {
                result.add(rs.next());
            }
        } finally {
            rs.close(); // Đảm bảo đóng kết quả
        }
        
        System.out.println("📋 Tìm thấy " + result.size() + " bookings của tour: " + tourId);
        return result;
        
    } catch (Exception e) {
        System.err.println("❌ Lỗi khi lấy bookings theo tour: " + e.getMessage());
        e.printStackTrace();
        return new ArrayList<>();
    }
}

    /**
     * Lấy bookings theo trạng thái
     *
     * @param status Trạng thái (PENDING, CONFIRMED, CANCELLED, COMPLETED)
     * @return List các booking có trạng thái tương ứng
     */
    public List<BookingLink> getBookingsByStatus(String status) {
        List<BookingLink> result = new ArrayList<>();

        try {
            List<BookingLink> allBookings = getAllBookings();

            for (BookingLink booking : allBookings) {
                if (status.equalsIgnoreCase(booking.getStatus())) {
                    result.add(booking);
                }
            }

            System.out.println("📋 Tìm thấy " + result.size() + " bookings có trạng thái: " + status);

        } catch (Exception e) {
            System.err.println("❌ Lỗi khi lấy bookings theo trạng thái: " + e.getMessage());
            e.printStackTrace();
        }

        return result;
    }

    /**
     * Đếm số lượng bookings
     *
     * @return Tổng số bookings
     */
    public long countBookings() {
        return HyperGraphDBManager.getInstance().count(BookingLink.class);
    }

    /**
     * Tính tổng doanh thu
     *
     * @return Tổng doanh thu từ tất cả bookings
     */
    public double calculateTotalRevenue() {
        double total = 0;

        try {
            List<BookingLink> allBookings = getAllBookings();

            for (BookingLink booking : allBookings) {
                if ("CONFIRMED".equals(booking.getStatus()) || "COMPLETED".equals(booking.getStatus())) {
                    total += booking.getTotalAmount();
                }
            }

            System.out.println("💰 Tổng doanh thu: " + String.format("%,.0f", total) + " VNĐ");

        } catch (Exception e) {
            System.err.println("❌ Lỗi khi tính tổng doanh thu: " + e.getMessage());
            e.printStackTrace();
        }

        return total;
    }

    /**
     * Hủy booking
     *
     * @param bookingId Mã booking cần hủy
     * @return true nếu thành công
     */
    public boolean cancelBooking(String bookingId) {
        try {
            BookingLink booking = findBookingById(bookingId);

            if (booking == null) {
                System.err.println("❌ Không tìm thấy booking: " + bookingId);
                return false;
            }

            booking.setStatus("CANCELLED");

            return updateBooking(bookingId, booking);

        } catch (Exception e) {
            System.err.println("❌ Lỗi khi hủy booking: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Xác nhận booking
     *
     * @param bookingId Mã booking cần xác nhận
     * @return true nếu thành công
     */
    public boolean confirmBooking(String bookingId) {
        try {
            BookingLink booking = findBookingById(bookingId);

            if (booking == null) {
                System.err.println("❌ Không tìm thấy booking: " + bookingId);
                return false;
            }

            booking.setStatus("CONFIRMED");

            return updateBooking(bookingId, booking);

        } catch (Exception e) {
            System.err.println("❌ Lỗi khi xác nhận booking: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Hoàn thành booking
     *
     * @param bookingId Mã booking cần hoàn thành
     * @return true nếu thành công
     */
    public boolean completeBooking(String bookingId) {
        try {
            BookingLink booking = findBookingById(bookingId);

            if (booking == null) {
                System.err.println("❌ Không tìm thấy booking: " + bookingId);
                return false;
            }

            booking.setStatus("COMPLETED");

            return updateBooking(bookingId, booking);

        } catch (Exception e) {
            System.err.println("❌ Lỗi khi hoàn thành booking: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public HGHandle createBooking(Customer customer, Tour tour, int adultCount,
            int childCount, Object bookingDetails, String notes) {
        try {
            // 1. TÌM HGHandle (ID đối tượng) từ String ID
            HGHandle customerHandle = customerService.getHandleByCustomerId(customer.getCustomerId());
            HGHandle tourHandle = tourService.getHandleByTourId(tour.getTourId());
            
            if (customerHandle == null || tourHandle == null) {
                 System.err.println("❌ Lỗi: Không tìm thấy Customer/Tour Handle. Dữ liệu chưa được add.");
                 return null;
            }

            // 2. TÍNH TOÁN VÀ TẠO HYPEREDGE
            String bookingId = generateBookingId();
            double totalAmount = (adultCount * tour.getPriceAdult()) + (childCount * tour.getPriceChild());

            BookingLink booking = new BookingLink();
            booking.setBookingId(bookingId);
            
            // CHỈNH SỬA: GÁN HANDLE CHO CÁC TARGETS
            booking.setCustomerHandle(customerHandle); 
            booking.setTourHandle(tourHandle);
            
            booking.setAdultCount(adultCount);
            booking.setChildCount(childCount);
            booking.setTotalAmount(totalAmount);
            booking.setStatus("Chờ xác nhận");
            booking.setNotes(notes);
            booking.setBookingDate(new Date());
            booking.setCreatedAt(new Date());

            // 3. Lưu vào database
            HGHandle handle = addBooking(booking);

            if (handle != null) {
                 System.out.println("✅ Đã tạo booking: " + bookingId
                         + " - Tổng tiền: " + String.format("%,.0f", totalAmount));
            }

            return handle;

        } catch (Exception e) {
            System.err.println("❌ Lỗi khi tạo booking: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    public List<BookingLink> getBookingsByCustomerId(String customerId) {
        List<BookingLink> result = new ArrayList<>();
        
        try {
            // 1. CHUYỂN STRING ID THÀNH HGHANDLE
            HGHandle customerHandle = customerService.getHandleByCustomerId(customerId);
            if (customerHandle == null) {
                System.out.println("⚠️ Không tìm thấy customer handle cho: " + customerId);
                return result; // Không tìm thấy khách, trả về list rỗng
            }
            
            // 2. TRUY VẤN GRAPH: Tìm tất cả Handle của Link chứa customerHandle
            HGQuery<HGHandle> query = HGQuery.make(graph, 
                hg.and(
                    hg.type(BookingLink.class),
                    hg.incident(customerHandle) // Tìm các Link mà CustomerHandle là một thành phần
                )
            );

            // 3. Thực thi và lặp để lấy kết quả
            HGSearchResult<HGHandle> rs = query.execute();
            try {
                while (rs.hasNext()) {
                    HGHandle bookingHandle = rs.next();
                    BookingLink booking = (BookingLink) graph.get(bookingHandle);
                    if (booking != null) {
                        result.add(booking);
                    }
                }
            } finally {
                rs.close(); 
            }
            
            System.out.println("📋 Tìm thấy " + result.size() + " bookings của khách hàng: " + customerId);
            return result;
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi lấy bookings theo khách hàng: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<BookingLink> getBookingsByTourId(String tourId) {
        List<BookingLink> result = new ArrayList<>();
        
        try {
            // 1. CHUYỂN STRING ID THÀNH HGHANDLE
            HGHandle tourHandle = tourService.getHandleByTourId(tourId);
            if (tourHandle == null) {
                System.out.println("⚠️ Không tìm thấy tour handle cho: " + tourId);
                return result;
            }
            
            // 2. TRUY VẤN GRAPH: Tìm tất cả Handle của Link chứa tourHandle
            HGQuery<HGHandle> query = HGQuery.make(graph, 
                hg.and(
                    hg.type(BookingLink.class),
                    hg.incident(tourHandle)
                )
            );
            
            HGSearchResult<HGHandle> rs = query.execute();
            try {
                while (rs.hasNext()) {
                    HGHandle bookingHandle = rs.next();
                    BookingLink booking = (BookingLink) graph.get(bookingHandle);
                    if (booking != null) {
                        result.add(booking);
                    }
                }
            } finally {
                rs.close(); 
            }

            System.out.println("📋 Tìm thấy " + result.size() + " bookings của tour: " + tourId);
            return result;
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi lấy bookings theo tour: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    private String generateBookingId() {
        long count = countBookings();
        String newId;
        int attempt = 0;
        
        // Thử tạo ID mới, kiểm tra xem đã tồn tại chưa
        do {
            newId = String.format("BK%03d", count + 1 + attempt);
            attempt++;
        } while (findBookingById(newId) != null && attempt < 100);
        
        return newId;
    }

}
