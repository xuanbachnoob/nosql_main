package database;

import models.*;
import services.*;
import org.hypergraphdb.HGHandle;
import java.util.*;

/**
 * Tạo dữ liệu mẫu cho hệ thống
 */
public class DataSeeder {

    private CustomerService customerService;
    private TourService tourService;
    private VehicleService vehicleService;
    private HotelService hotelService;
    private BookingService bookingService;
    private RelationshipService relationshipService;

    public DataSeeder() {
        this.customerService = new CustomerService();
        this.tourService = new TourService();
        this.vehicleService = new VehicleService();
        this.hotelService = new HotelService();
        this.bookingService = new BookingService();
        this.relationshipService = new RelationshipService();
    }

    /**
     * Seed tất cả dữ liệu
     */
    public void seedAll() {
        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║   🌱 BẮT ĐẦU SEED DỮ LIỆU MẪU...            ║");
        System.out.println("╚═══════════════════════════════════════════════╝\n");
        seedCustomers();
        seedVehicles();
        seedHotels();
        seedTours();
        
        seedBookings();

        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║   🎉 SEED DỮ LIỆU HOÀN TẤT!                 ║");
        System.out.println("╚═══════════════════════════════════════════════╝\n");
    }

    /**
     * Seed Accounts (Admin)
     */


    /**
     * Seed Employees
     */
    
    /**
     * Seed Vehicles
     */
    private void seedVehicles() {
        System.out.println("📌 Đang seed Vehicles...");

        Vehicle v1 = new Vehicle("VH001", "30A-12345", "Xe khách 16 chỗ", 16);
        vehicleService.addVehicle(v1);

        Vehicle v2 = new Vehicle("VH002", "51B-67890", "Xe khách 45 chỗ", 45);
        vehicleService.addVehicle(v2);

        Vehicle v3 = new Vehicle("VH003", "92C-11111", "Xe khách 29 chỗ", 29);
        vehicleService.addVehicle(v3);

        Vehicle v4 = new Vehicle("VH004", "29D-22222", "Xe limousine 9 chỗ", 9);
        vehicleService.addVehicle(v4);

        Vehicle v5 = new Vehicle("VH005", "43E-33333", "Xe khách 16 chỗ", 16);
        vehicleService.addVehicle(v5);

        System.out.println("✅ Đã seed 5 vehicles\n");
    }

    /**
     * Seed Hotels
     */
    private void seedHotels() {
    System.out.println("📌 Đang seed Hotels...");

    Hotel h1 = new Hotel("HT001", "Vinpearl Phú Quốc", "0297123456", "Bãi Dài, Gành Dầu, Phú Quốc");
    hotelService.addHotel(h1);

    Hotel h2 = new Hotel("HT002", "Mường Thanh Đà Lạt", "0263383888", "02 Trần Phú, Đà Lạt");
    hotelService.addHotel(h2);

    Hotel h3 = new Hotel("HT003", "Sheraton Nha Trang", "0258388000", "26-28 Trần Phú, Nha Trang");
    hotelService.addHotel(h3);

    Hotel h4 = new Hotel("HT004", "Sapa Jade Hill Resort", "0214387888", "Mường Hoa, Sa Pa");
    hotelService.addHotel(h4);

    Hotel h5 = new Hotel("HT005", "Furama Resort Đà Nẵng", "0236384733", "68 Hồ Xuân Hương, Đà Nẵng");
    hotelService.addHotel(h5);

    System.out.println("✅ Đã seed 5 hotels\n");
}

    /**
     * Seed Tours
     */
    private void seedTours() {
        System.out.println("📌 Đang seed Tours...");

        Calendar cal = Calendar.getInstance();

        // Tour 1: Phú Quốc
        cal.set(2025, Calendar.DECEMBER, 1);
        Date dep1 = cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, 2);
        Date ret1 = cal.getTime();

        Tour t1 = new Tour();
        t1.setTourId("TR001");
        t1.setTourName("Du lịch Phú Quốc 3N2Đ");
        t1.setDestination("Phú Quốc");
        t1.setDuration("3 ngày 2 đêm");
        t1.setDepartureDate(dep1);
        t1.setReturnDate(ret1);
        t1.setPriceAdult(5500000);
        t1.setPriceChild(3500000);
        t1.setPriceInfant(0);
        t1.setMaxParticipants(30);
        t1.setCurrentParticipants(0);
        t1.setStatus("Hoạt động");
        t1.setDescription("Khám phá đảo ngọc Phú Quốc với bãi biển tuyệt đẹp");
        t1.setItinerary("Ngày 1: TP.HCM - Phú Quốc - Nhận phòng\nNgày 2: Tham quan Nam đảo\nNgày 3: Tham quan Bắc đảo - Về");

        t1.setCreatedAt(new Date());
        tourService.addTour(t1);

        // Gán xe và khách sạn cho tour
        relationshipService.assignLogisticsToTour("TR001", "VH002","HT001");

        // Tour 2: Đà Lạt
        cal.set(2025, Calendar.DECEMBER, 10);
        Date dep2 = cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, 3);
        Date ret2 = cal.getTime();

        Tour t2 = new Tour();
        t2.setTourId("TR002");
        t2.setTourName("Đà Lạt Mộng Mơ 4N3Đ");
        t2.setDestination("Đà Lạt");
        t2.setDuration("4 ngày 3 đêm");
        t2.setDepartureDate(dep2);
        t2.setReturnDate(ret2);
        t2.setPriceAdult(4500000);
        t2.setPriceChild(2800000);
        t2.setPriceInfant(0);
        t2.setMaxParticipants(25);
        t2.setCurrentParticipants(0);
        t2.setStatus("Hoạt động");
        t2.setDescription("Thành phố ngàn hoa với khí hậu mát mẻ quanh năm");
        t2.setItinerary("Ngày 1: TP.HCM - Đà Lạt\nNgày 2: Tham quan thác Datanla, hồ Tuyền Lâm\nNgày 3: Langbiang, làng cù lần\nNgày 4: Chợ Đà Lạt - Về");

        t2.setCreatedAt(new Date());
        tourService.addTour(t2);

        relationshipService.assignLogisticsToTour("TR002", "VH003","HT002");

        // Tour 3: Nha Trang
        cal.set(2025, Calendar.DECEMBER, 15);
        Date dep3 = cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, 2);
        Date ret3 = cal.getTime();

        Tour t3 = new Tour();
        t3.setTourId("TR003");
        t3.setTourName("Nha Trang Biển Xanh 3N2Đ");
        t3.setDestination("Nha Trang");
        t3.setDuration("3 ngày 2 đêm");
        t3.setDepartureDate(dep3);
        t3.setReturnDate(ret3);
        t3.setPriceAdult(4200000);
        t3.setPriceChild(2500000);
        t3.setPriceInfant(0);
        t3.setMaxParticipants(35);
        t3.setCurrentParticipants(0);
        t3.setStatus("Hoạt động");
        t3.setDescription("Thành phố biển đẹp nhất Việt Nam");
        t3.setItinerary("Ngày 1: TP.HCM - Nha Trang - Tắm biển\nNgày 2: Tour 4 đảo\nNgày 3: Vinpearl Land - Về");

        t3.setCreatedAt(new Date());
        tourService.addTour(t3);

        relationshipService.assignLogisticsToTour("TR001", "VH002", "HT001");

        // Tour 4: Sa Pa
        cal.set(2025, Calendar.NOVEMBER, 20);
        Date dep4 = cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, 2);
        Date ret4 = cal.getTime();

        Tour t4 = new Tour();
        t4.setTourId("TR004");
        t4.setTourName("Sa Pa Mùa Lúa Chín 3N2Đ");
        t4.setDestination("Sa Pa");
        t4.setDuration("3 ngày 2 đêm");
        t4.setDepartureDate(dep4);
        t4.setReturnDate(ret4);
        t4.setPriceAdult(3800000);
        t4.setPriceChild(2200000);
        t4.setPriceInfant(0);
        t4.setMaxParticipants(20);
        t4.setCurrentParticipants(0);
        t4.setStatus("Hoạt động");
        t4.setDescription("Chinh phục đỉnh Fansipan và ruộng bậc thang");
        t4.setItinerary("Ngày 1: Hà Nội - Sa Pa\nNgày 2: Fansipan, bản Cát Cát\nNgày 3: Thác Bạc - Về");

        t4.setCreatedAt(new Date());
        tourService.addTour(t4);

        relationshipService.assignLogisticsToTour("TR004", "VH001","HT004");

        // Tour 5: Đà Nẵng - Hội An
        cal.set(2025, Calendar.DECEMBER, 5);
        Date dep5 = cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, 3);
        Date ret5 = cal.getTime();

        Tour t5 = new Tour();
        t5.setTourId("TR005");
        t5.setTourName("Đà Nẵng - Hội An 4N3Đ");
        t5.setDestination("Đà Nẵng");
        t5.setDuration("4 ngày 3 đêm");
        t5.setDepartureDate(dep5);
        t5.setReturnDate(ret5);
        t5.setPriceAdult(5200000);
        t5.setPriceChild(3200000);
        t5.setPriceInfant(0);
        t5.setMaxParticipants(28);
        t5.setCurrentParticipants(0);
        t5.setStatus("Hoạt động");
        t5.setDescription("Khám phá hai thành phố di sản");
        t5.setItinerary("Ngày 1: TP.HCM - Đà Nẵng\nNgày 2: Bà Nà Hills\nNgày 3: Hội An cổ trấn\nNgày 4: Cù Lao Chàm - Về");

        t5.setCreatedAt(new Date());
        tourService.addTour(t5);

        relationshipService.assignLogisticsToTour("TR005", "VH003","HT005");

        System.out.println("✅ Đã seed 5 tours với relationships\n");
    }

    /**
     * Seed Customers
     */
    /**
 * Seed Customers (bao gồm Admin, Employee, Customer, Guest)
 */

private void seedCustomers() {
    System.out.println("📌 Đang seed Customers...");

    Calendar cal = Calendar.getInstance();

    // ✅ 1. ADMIN
    cal.set(1985, Calendar.JANUARY, 15);
    Customer admin = new Customer();
    admin.setCustomerId("CUS001");
    admin.setUsername("admin");
    admin.setPassword("admin123");
    admin.setFullName("Nguyễn Quản Trị");
    admin.setPhone("0900000001");
    admin.setEmail("admin@tourcompany.vn");
    admin.setAddress("123 Trần Hưng Đạo, Q1, TP.HCM");
    admin.setDateOfBirth(cal.getTime());
    admin.setIdCard("079085000001");
    admin.setGender("MALE");
    admin.setAccountType("ADMIN");
    customerService.addCustomer(admin);

    // ✅ 2. CUSTOMER 1 - Xuân Bách
    cal.set(1995, Calendar.MARCH, 20);
    Customer c1 = new Customer();
    c1.setCustomerId("CUS002");
    c1.setUsername("xuanbachnoob");
    c1.setPassword("123456");
    c1.setFullName("Trần Xuân Bách");
    c1.setPhone("0912345678");
    c1.setEmail("xuanbachnoob@gmail.com");
    c1.setAddress("456 Nguyễn Văn Cừ, Q5, TP.HCM");
    c1.setDateOfBirth(cal.getTime());
    c1.setIdCard("079095111222");
    c1.setGender("MALE");
    c1.setAccountType("CUSTOMER");
    customerService.addCustomer(c1);

    // ✅ 3. CUSTOMER 2 - Nguyễn Văn An
    cal.set(1992, Calendar.JULY, 10);
    Customer c2 = new Customer();
    c2.setCustomerId("CUS003");
    c2.setUsername("nguyenvanan");
    c2.setPassword("123456");
    c2.setFullName("Nguyễn Văn An");
    c2.setPhone("0923456789");
    c2.setEmail("nguyenvanan@gmail.com");
    c2.setAddress("789 Lê Văn Việt, Q9, TP.HCM");
    c2.setDateOfBirth(cal.getTime());
    c2.setIdCard("079092333444");
    c2.setGender("MALE");
    c2.setAccountType("CUSTOMER");
    customerService.addCustomer(c2);

    // ✅ 4. CUSTOMER 3 - Trần Thị Bình
    cal.set(1994, Calendar.NOVEMBER, 5);
    Customer c3 = new Customer();
    c3.setCustomerId("CUS004");
    c3.setUsername("tranthibinh");
    c3.setPassword("123456");
    c3.setFullName("Trần Thị Bình");
    c3.setPhone("0934567890");
    c3.setEmail("tranthibinh@gmail.com");
    c3.setAddress("321 Điện Biên Phủ, Q3, TP.HCM");
    c3.setDateOfBirth(cal.getTime());
    c3.setIdCard("079094555666");
    c3.setGender("FEMALE");
    c3.setAccountType("CUSTOMER");
    customerService.addCustomer(c3);

    // ✅ 5. CUSTOMER 4 - Lê Văn Cường
    cal.set(1990, Calendar.MAY, 25);
    Customer c4 = new Customer();
    c4.setCustomerId("CUS005");
    c4.setUsername("levancuong");
    c4.setPassword("123456");
    c4.setFullName("Lê Văn Cường");
    c4.setPhone("0945678901");
    c4.setEmail("levancuong@gmail.com");
    c4.setAddress("654 Pasteur, Q1, TP.HCM");
    c4.setDateOfBirth(cal.getTime());
    c4.setIdCard("079090777888");
    c4.setGender("MALE");
    c4.setAccountType("CUSTOMER");
    customerService.addCustomer(c4);

    // ✅ 6. CUSTOMER 5 - Phạm Thị Dung
    cal.set(1993, Calendar.SEPTEMBER, 12);
    Customer c5 = new Customer();
    c5.setCustomerId("CUS006");
    c5.setUsername("phamthidung");
    c5.setPassword("123456");
    c5.setFullName("Phạm Thị Dung");
    c5.setPhone("0956789012");
    c5.setEmail("phamthidung@gmail.com");
    c5.setAddress("987 Võ Văn Tần, Q3, TP.HCM");
    c5.setDateOfBirth(cal.getTime());
    c5.setIdCard("079093999000");
    c5.setGender("FEMALE");
    c5.setAccountType("CUSTOMER");
    customerService.addCustomer(c5);

    System.out.println("✅ Đã seed 6 customers:");
    System.out.println("   - 1 Admin (admin/admin123)");
    System.out.println("   - 5 Customers:");
    System.out.println("     • xuanbachnoob/123456");
    System.out.println("     • nguyenvanan/123456");
    System.out.println("     • tranthibinh/123456");
    System.out.println("     • levancuong/123456");
    System.out.println("     • phamthidung/123456");
    System.out.println();
}

    /**
     * Seed Bookings
     */
    private void seedBookings() {
    System.out.println("📌 Đang seed Bookings...");
    
    int successCount = 0;
    int failCount = 0;

    try {
        // ============ Booking 1: CUS001 đặt tour Phú Quốc ============
        System.out.println("\n🔍 Tạo Booking 1...");
        Customer c1 = customerService.findCustomerById("CUS001");
        Tour t1 = tourService.findTourById("TR001");
        
        if (c1 == null) {
            System.err.println("❌ Không tìm thấy Customer CUS001");
            failCount++;
        } else if (t1 == null) {
            System.err.println("❌ Không tìm thấy Tour TR001");
            failCount++;
        } else {
            List<BookingDetail> details1 = new ArrayList<>();
            Calendar cal = Calendar.getInstance();
            cal.set(1990, Calendar.MAY, 15);

            BookingDetail bd1 = new BookingDetail();
            bd1.setPassengerName("Nguyễn Văn An");
            bd1.setPassengerType("ADULT");
            bd1.setDateOfBirth(cal.getTime());
            bd1.setGender("MALE");
            bd1.setIdCard("079090123456");
            details1.add(bd1);

            cal.set(1992, Calendar.AUGUST, 20);
            BookingDetail bd2 = new BookingDetail();
            bd2.setPassengerName("Trần Thị Bình");
            bd2.setPassengerType("ADULT");
            bd2.setDateOfBirth(cal.getTime());
            bd2.setGender("FEMALE");
            bd2.setIdCard("079092987654");
            details1.add(bd2);

            HGHandle handle1 = bookingService.createBooking(c1, t1, 2, 0, details1, "Yêu cầu phòng tầng cao");
            
            if (handle1 != null) {
                System.out.println("✅ Booking 1 created successfully");
                successCount++;
            } else {
                System.err.println("❌ Booking 1 failed");
                failCount++;
            }
        }

        // ============ Booking 2: CUS002 đặt tour Đà Lạt ============
        System.out.println("\n🔍 Tạo Booking 2...");
        Customer c2 = customerService.findCustomerById("CUS002");
        Tour t2 = tourService.findTourById("TR002");
        
        if (c2 == null) {
            System.err.println("❌ Không tìm thấy Customer CUS002");
            failCount++;
        } else if (t2 == null) {
            System.err.println("❌ Không tìm thấy Tour TR002");
            failCount++;
        } else {
            List<BookingDetail> details2 = new ArrayList<>();
            Calendar cal = Calendar.getInstance();
            
            cal.set(1992, Calendar.AUGUST, 20);
            BookingDetail bd3 = new BookingDetail();
            bd3.setPassengerName("Trần Thị Bình");
            bd3.setPassengerType("ADULT");
            bd3.setDateOfBirth(cal.getTime());
            bd3.setGender("FEMALE");
            details2.add(bd3);

            cal.set(2018, Calendar.MARCH, 10);
            BookingDetail bd4 = new BookingDetail();
            bd4.setPassengerName("Trần Văn Nhỏ");
            bd4.setPassengerType("CHILD");
            bd4.setDateOfBirth(cal.getTime());
            bd4.setGender("MALE");
            details2.add(bd4);

            HGHandle handle1 = bookingService.createBooking(c1, t1, 2, 0, details1, "Yêu cầu phòng tầng cao");
            
            if (handle1 != null) {
                // Cập nhật status thành "Đã xác nhận" để tính vào doanh thu
                BookingLink booking1 = (BookingLink) HyperGraphDBManager.getInstance().getGraph().get(handle1);
                if (booking1 != null) {
                    booking1.setStatus("Đã xác nhận");
                    HyperGraphDBManager.getInstance().getGraph().update(booking1);
                }
                System.out.println("✅ Booking 1 created successfully");
                successCount++;
            } else {
                System.err.println("❌ Booking 1 failed");
                failCount++;
            }
        }

        // ============ Booking 3: CUS003 đặt tour Nha Trang ============
        System.out.println("\n🔍 Tạo Booking 3...");
        Customer c3 = customerService.findCustomerById("CUS003");
        Tour t3 = tourService.findTourById("TR003");
        
        if (c3 == null) {
            System.err.println("❌ Không tìm thấy Customer CUS003");
            failCount++;
        } else if (t3 == null) {
            System.err.println("❌ Không tìm thấy Tour TR003");
            failCount++;
        } else {
            List<BookingDetail> details3 = new ArrayList<>();
            Calendar cal = Calendar.getInstance();
            
            cal.set(1988, Calendar.MARCH, 10);
            BookingDetail bd5 = new BookingDetail();
            bd5.setPassengerName("Lê Văn Cường");
            bd5.setPassengerType("ADULT");
            bd5.setDateOfBirth(cal.getTime());
            bd5.setGender("MALE");
            bd5.setIdCard("079088111222");
            details3.add(bd5);

            HGHandle handle3 = bookingService.createBooking(c3, t3, 1, 0, details3, "Không ăn hải sản");
            
            if (handle3 != null) {
                // Cập nhật status thành "Đã xác nhận" để tính vào doanh thu
                BookingLink booking3 = (BookingLink) HyperGraphDBManager.getInstance().getGraph().get(handle3);
                if (booking3 != null) {
                    booking3.setStatus("Đã xác nhận");
                    HyperGraphDBManager.getInstance().getGraph().update(booking3);
                }
                System.out.println("✅ Booking 3 created successfully");
                successCount++;
            } else {
                System.err.println("❌ Booking 3 failed");
                failCount++;
            }   }
                System.out.println("✅ Booking 2 created successfully");
                successCount++;
            } else {
                System.err.println("❌ Booking 2 failed");
                failCount++;
            }
        }
        
        // ✅ KẾT QUẢ
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("✅ Bookings thành công: " + successCount);
        if (failCount > 0) {
            System.err.println("❌ Bookings thất bại: " + failCount);
        }
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
        
    } catch (Exception e) {
        System.err.println("❌ Lỗi nghiêm trọng khi seed bookings: " + e.getMessage());
        e.printStackTrace();
    }
}
}
