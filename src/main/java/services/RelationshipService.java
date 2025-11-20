package services;

import database.HyperGraphDBManager;
import models.*;
import org.hypergraphdb.*;
import org.hypergraphdb.HGQuery.hg;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Service quản lý các quan hệ Graph (Edges) ĐÂY LÀ ĐIỂM MẠNH CỦA HYPERGRAPHDB!
 */
public class RelationshipService {

    private HyperGraphDBManager dbManager;
    private HyperGraph graph;
    private TourService tourService;
    private VehicleService vehicleService;
    private HotelService hotelService;
    private CustomerService customerService;
    private BookingService bookingService;

    public RelationshipService() {
        this.dbManager = HyperGraphDBManager.getInstance();
        this.graph = dbManager.getGraph();
        this.tourService = new TourService(); 
        this.vehicleService = new VehicleService();
        this.hotelService = new HotelService();
        this.customerService = new CustomerService();
        this.bookingService = new BookingService();
    }

    // ============================================
    // TẠO CÁC EDGES (Quan hệ)
    // ============================================
    /**
     * Gán xe cho tour Tour --[USES_VEHICLE]--> Vehicle
     */
   public boolean assignLogisticsToTour(String tourId, String vehicleId, String hotelId) {
        // Giả định các service đã được khởi tạo trong constructor
        TourService tourService = new TourService(); 
        VehicleService vehicleService = new VehicleService();
        HotelService hotelService = new HotelService();

        try {
            graph.getTransactionManager().beginTransaction();

            // 1. Lấy Handles (ID đối tượng) - Cần thiết cho Graph DB
            HGHandle tourHandle = tourService.getHandleByTourId(tourId);
            HGHandle vehicleHandle = vehicleService.getHandleByVehicleId(vehicleId);
            HGHandle hotelHandle = hotelService.getHandleByHotelId(hotelId);

            if (tourHandle == null || vehicleHandle == null || hotelHandle == null) {
                System.err.println("❌ Không tìm thấy ít nhất một đối tượng cốt lõi!");
                graph.getTransactionManager().abort();
                return false;
            }

            // 2. Xóa Link hậu cần cũ (Dùng hàm hỗ trợ đã sửa)
            removeExistingLogistics(tourHandle);

            // 3. TẠO HYPEREDGE BẬC 3 (TourLogisticsLink)
            // Đây là cách đúng: Mối quan hệ được lưu trong Link, không phải trong Tour POJO
            TourLogisticsLink link = new TourLogisticsLink(tourHandle, vehicleHandle, hotelHandle);
            graph.add(link);

            // 4. KHÔNG CẦN: XÓA CÁC DÒNG CẬP NHẬT POJO CŨ (tour.setVehicleId...)
            // Mối quan hệ đã được lưu.

            graph.getTransactionManager().endTransaction(true);
            System.out.println("✅ Đã cấu hình Hậu cần Bậc 3 cho tour: " + tourId);
            return true;

        } catch (Exception e) {
            graph.getTransactionManager().abort();
            System.err.println("❌ Lỗi khi gán Logistics Bậc 3: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    private void removeExistingLogistics(HGHandle tourHandle) {
        // ... (Code sử dụng hg.findAll và hg.type(TourLogisticsLink.class) để xóa Link cũ) ...
        // (Đây là hàm mà tôi đã hướng dẫn bạn viết trước đó)
        
        // Ví dụ đơn giản:
        List<HGHandle> oldEdges = hg.findAll(graph,
            hg.and(
                hg.type(TourLogisticsLink.class),
                hg.incident(tourHandle)
            )
        );
        for (HGHandle edgeHandle : oldEdges) {
            graph.remove(edgeHandle);
        }
    }

    

    // ============================================
    // GRAPH TRAVERSAL QUERIES (TRUY VẤN NÂNG CAO)
    // ============================================
    /**
     * Tìm tất cả Tour mà Customer đã đặt Customer --[CREATED]--> Booking
     * --[FOR_TOUR]--> Tour
     */
    public List<Tour> getToursBookedByCustomer(String customerId) {
    List<Tour> tours = new ArrayList<>();
    Set<HGHandle> uniqueTourHandles = new HashSet<>(); // Dùng Set để tránh trùng lặp
    try {
        // Giả định các service đã được khởi tạo trong constructor
        CustomerService customerService = new CustomerService();
        TourService tourService = new TourService();
        // 1. TÌM HANDLE: Lấy HGHandle của Customer từ String ID
        HGHandle customerHandle = customerService.getHandleByCustomerId(customerId);
        if (customerHandle == null) {
            System.out.println("️ Khách hàng không tồn tại. ID: " + customerId);
            return tours;
        }
        // 2. TRUY VẤN GRAPH: Tìm tất cả BookingLink có liên quan đến Handle Customer
        HGQuery<BookingLink> bookingQuery = HGQuery.make(graph,
            hg.and(
                hg.type(BookingLink.class),
                hg.incident(customerHandle)
            )
        );
        // 3. Duyệt qua các BookingLink để lấy Handle của Tour (Target 1)
        HGSearchResult<BookingLink> rs = bookingQuery.execute();
        
        try {
            while (rs.hasNext()) {
                BookingLink booking = rs.next();
                // Target 1 (vị trí 1) là Tour Handle trong BookingLink
                HGHandle tourHandle = booking.getTargetAt(1); 
                uniqueTourHandles.add(tourHandle); 
            }
        } finally {
            rs.close(); // Quan trọng: Đóng result set
        }
        // 4. Lấy đối tượng Tour (POJO) từ các Handles đã tìm được
        for (HGHandle tourHandle : uniqueTourHandles) {
            tours.add(graph.get(tourHandle));
        }
        System.out.println(" Tìm thấy " + tours.size() + " tours đã đặt bởi customer " + customerId);

    } catch (Exception e) {
        System.err.println(" Lỗi nghiêm trọng khi tìm tours: " + e.getMessage());
    }
    return tours;
}

    /**
     * Tìm tất cả Hotel mà Customer đã ở Customer --[CREATED]--> Booking
     * --[FOR_TOUR]--> Tour --[STAYS_AT]--> Hotel
     */
   public List<Hotel> getHotelsVisitedByCustomer(String customerId) {
    List<Hotel> hotels = new ArrayList<>();
    
    try {
        // XÓA DÒNG NÀY: TourService tourService = new TourService();
        HotelService hotelService = new HotelService(); // Giữ lại cái này (Nếu chưa khởi tạo toàn cục)

        // Bước 1: Lấy tất cả Tours mà khách hàng đã đặt (Đã tối ưu hóa ở hàm trước)
        // LÚC NÀY, NÓ DÙNG BIẾN TOÀN CỤC (this.tourService)
        List<Tour> toursBooked = getToursBookedByCustomer(customerId); 

        // 2. Lặp qua các Tours đã đặt và tìm Link Hậu cần tương ứng
        for (Tour tour : toursBooked) {
            // ✅ SỬA LỖI Ở ĐÂY: Dùng biến toàn cục `this.tourService`
            HGHandle tourHandle = tourService.getHandleByTourId(tour.getTourId()); 
            if (tourHandle == null) continue;

            // 3. Truy vấn TourLogisticsLink (Hyperedge Bậc 3) chứa TourHandle này
            TourLogisticsLink link = graph.findOne(
                hg.and(
                    hg.type(TourLogisticsLink.class),
                    hg.incident(tourHandle)
                )
            );
            
            if (link != null) {
                // 4. Lấy Handle của Hotel từ Link (Target 2)
                HGHandle hotelHandle = link.getTargetAt(2); 
                Hotel hotel = (Hotel) graph.get(hotelHandle); 
                
                // 5. Thêm vào danh sách (nếu chưa có)
                if (hotel != null && !hotels.contains(hotel)) {
                    hotels.add(hotel);
                }
            }
        }

        System.out.println("✅ Customer " + customerId + " đã ở " + hotels.size() + " khách sạn");

    } catch (Exception e) {
        System.err.println("❌ Lỗi khi tìm hotels: " + e.getMessage());
    }

    return hotels;
}
    /**
     * Tìm tất cả Customer đã đặt tour sử dụng Vehicle cụ thể Vehicle
     * <--[USES_VEHICLE]-- Tour <--[FOR_TOUR]-- Booking <--[CREATED]-- Customer
     */
    public List<Customer> getCustomersUsingVehicle(String vehicleId) {
    List<Customer> customers = new ArrayList<>();
    Set<HGHandle> customerHandles = new HashSet<>(); // Dùng Set để lấy Unique Customer

    try {
        // 1. Lấy Handle của Vehicle
        VehicleService vehicleService = new VehicleService();
        HGHandle vehicleHandle = vehicleService.getHandleByVehicleId(vehicleId);
        if (vehicleHandle == null) return customers;

        // 2. TRUY VẤN BƯỚC 1: Tìm tất cả TourLogisticsLink (Bậc 3) có chứa Vehicle Handle này
        HGQuery<TourLogisticsLink> logisticsQuery = HGQuery.make(graph,
            hg.and(
                hg.type(TourLogisticsLink.class),
                hg.incident(vehicleHandle)
            )
        );

        // 3. Lặp qua các Link Hậu cần để lấy các Tour Handles (Target 0)
        HGSearchResult<TourLogisticsLink> rsLogistics = logisticsQuery.execute();
        List<HGHandle> tourHandlesUsingVehicle = new ArrayList<>();
        try {
            while (rsLogistics.hasNext()) {
                TourLogisticsLink link = rsLogistics.next();
                tourHandlesUsingVehicle.add(link.getTargetAt(0)); // Tour là Target 0
            }
        } finally {
            rsLogistics.close();
        }

        // 4. TRUY VẤN BƯỚC 2: Tìm TẤT CẢ BookingLink liên quan đến các Tour này
        for (HGHandle tourHandle : tourHandlesUsingVehicle) {
            HGQuery<BookingLink> bookingQuery = HGQuery.make(graph,
                hg.and(
                    hg.type(BookingLink.class),
                    hg.incident(tourHandle) // Tìm Booking chứa Tour này
                )
            );
            
            HGSearchResult<BookingLink> rsBooking = bookingQuery.execute();
            try {
                while (rsBooking.hasNext()) {
                    BookingLink booking = rsBooking.next();
                    // Target 0 là Customer trong BookingLink
                    customerHandles.add(booking.getTargetAt(0)); 
                }
            } finally {
                rsBooking.close();
            }
        }

        // 5. Lấy đối tượng Customer (POJO) từ các Handles đã tìm được
        for (HGHandle customerHandle : customerHandles) {
            customers.add(graph.get(customerHandle));
        }

        System.out.println("✅ Có " + customers.size() + " khách hàng đã dùng xe " + vehicleId);

    } catch (Exception e) {
        System.err.println("❌ Lỗi khi tìm customers dùng Vehicle: " + e.getMessage());
    }

    return customers;
}

    /**
     * Tìm tất cả Tours sử dụng một Vehicle
     */
    public List<Tour> getToursUsingVehicle(String vehicleId) {
    List<Tour> result = new ArrayList<>();
    
    try {
       
        // 1. Lấy Handle của Vehicle từ String ID
        HGHandle vehicleHandle = vehicleService.getHandleByVehicleId(vehicleId);
        if (vehicleHandle == null) return result;
        
        // 2. TRUY VẤN GRAPH: Tìm tất cả TourLogisticsLink (Hyperedge Bậc 3) chứa VehicleHandle
        HGQuery<TourLogisticsLink> query = HGQuery.make(graph,
            hg.and(
                hg.type(TourLogisticsLink.class), // Tìm Link Logistics
                hg.incident(vehicleHandle) // Link phải chứa ID của Vehicle này
            )
        );

        // 3. Duyệt qua các Links để lấy Tour Handle (Target 0)
        HGSearchResult<TourLogisticsLink> rs = query.execute();
        try {
            while (rs.hasNext()) {
                TourLogisticsLink link = rs.next();
                HGHandle tourHandle = link.getTargetAt(0); // Tour là Target 0
                result.add(graph.get(tourHandle)); // Lấy đối tượng Tour POJO
            }
        } finally {
            rs.close(); // Quan trọng: Đóng result set
        }

    } catch (Exception e) {
        System.err.println("❌ Lỗi khi tìm Tours sử dụng Vehicle: " + e.getMessage());
    }
    return result;
}

    /**
     * Tìm tất cả Tours ở một Hotel
     */
    public List<Tour> getToursStayingAtHotel(String hotelId) {
    List<Tour> result = new ArrayList<>();
    
    try {
       
        
        // 1. Lấy Handle của Hotel từ String ID
        HGHandle hotelHandle = hotelService.getHandleByHotelId(hotelId);
        if (hotelHandle == null) return result;
        
        // 2. TRUY VẤN GRAPH: Tìm tất cả TourLogisticsLink có chứa HotelHandle
        HGQuery<TourLogisticsLink> query = HGQuery.make(graph,
            hg.and(
                hg.type(TourLogisticsLink.class),
                hg.incident(hotelHandle) // Link phải chứa ID của Hotel này
            )
        );

        // 3. Duyệt qua các Links để lấy Tour Handle (Target 0)
        HGSearchResult<TourLogisticsLink> rs = query.execute();
        try {
            while (rs.hasNext()) {
                TourLogisticsLink link = rs.next();
                HGHandle tourHandle = link.getTargetAt(0); // Tour là Target 0
                result.add(graph.get(tourHandle)); // Lấy đối tượng Tour POJO
            }
        } finally {
            rs.close(); // Đóng result set
        }

    } catch (Exception e) {
        System.err.println("❌ Lỗi khi tìm Tours ở Hotel: " + e.getMessage());
    }
    return result;
}
}

