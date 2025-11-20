package models; // Đặt nó vào gói POJO của bạn

import java.io.Serializable;
import java.util.Date;
import org.hypergraphdb.HGHandle; 
import org.hypergraphdb.HGLink;

/**
 * Model BookingLink (Vé/Phiếu đặt) - LỚP HYPEREDGE CHÍNH XÁC
 * Kết nối Customer và Tour (Thay thế cho Booking POJO).
 */
public class BookingLink implements HGLink, Serializable {

    private static final long serialVersionUID = 1L;

    // --- 1. TARGETS (Sử dụng HGHandle thay cho String FK) ---
    private HGHandle customerHandle; // ID của đối tượng Customer/User
    private HGHandle tourHandle;     // ID của đối tượng Tour

    // --- 2. Dữ liệu Riêng của Vé (GIỮ NGUYÊN các trường chi tiết của bạn) ---
    private String bookingId;
    private int adultCount;
    private int childCount;
    private double totalAmount;
    private String status; 
    private Date bookingDate; 
    private String paymentMethod; 
    private String notes; 
    private Date createdAt; 
    
    // Constructors
    public BookingLink() {
        this.status = "Chờ xác nhận";
        this.bookingDate = new Date();
        this.createdAt = new Date();
    }

    /**
     * Constructor yêu cầu bởi HyperGraphDB để deserialize Link
     * QUAN TRỌNG: Constructor này BẮT BUỘC cho HGLink
     */
    public BookingLink(HGHandle[] handles) {
        this(); // Gọi constructor rỗng để khởi tạo các giá trị mặc định
        if (handles != null && handles.length >= 2) {
            this.customerHandle = handles[0];
            this.tourHandle = handles[1];
        }
    }

    /**
     * Constructor đầy đủ để tạo Link
     */
    public BookingLink(HGHandle customerHandle, HGHandle tourHandle, String bookingId, 
                       int adultCount, int childCount, double totalAmount) {
        this(); // Gọi constructor rỗng
        this.customerHandle = customerHandle;
        this.tourHandle = tourHandle;
        this.bookingId = bookingId;
        this.adultCount = adultCount;
        this.childCount = childCount;
        this.totalAmount = totalAmount;
    }
    
    // ==================== HÀM BẮT BUỘC CỦA HGLink ====================
    
    @Override
    public int getArity() {
        // Bậc 2: Nối Customer và Tour
        return 2;
    }

    @Override
    public HGHandle getTargetAt(int i) {
        if (i == 0) return customerHandle;
        if (i == 1) return tourHandle;
        throw new IndexOutOfBoundsException();
    }

    @Override
    public void notifyTargetHandleUpdate(int i, HGHandle handle) {
        if (i == 0) this.customerHandle = handle;
        if (i == 1) this.tourHandle = handle;
    }
    
    @Override
    public void notifyTargetRemoved(int i) {
        // Logic xử lý khi một Tour hoặc Customer bị xóa
        if (i == 0 || i == 1) {
            this.status = "CANCELLED";
            this.notes = "Tự động hủy vì đối tượng liên kết đã bị xóa.";
        }
    }
    
    // ==================== GETTERS & SETTERS (Đã sửa Handle) ====================
    
    public HGHandle getCustomerHandle() { return customerHandle; }
    public void setCustomerHandle(HGHandle customerHandle) { this.customerHandle = customerHandle; }

    public HGHandle getTourHandle() { return tourHandle; }
    public void setTourHandle(HGHandle tourHandle) { this.tourHandle = tourHandle; }

    // --- (Các Getters/Setters cũ của bạn giữ nguyên) ---

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }
    public int getAdultCount() { return adultCount; }
    public void setAdultCount(int adultCount) { this.adultCount = adultCount; }
    public int getChildCount() { return childCount; }
    public void setChildCount(int childCount) { this.childCount = childCount; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Date getBookingDate() { return bookingDate; }
    public void setBookingDate(Date bookingDate) { this.bookingDate = bookingDate; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
    
    // ==================== BUSINESS METHODS & OVERRIDE METHODS ====================
    // (Giữ nguyên các hàm Business Logic, toString, equals, hashCode của bạn)

    public int getTotalParticipants() { return adultCount + childCount; }
    public boolean isConfirmed() { return "CONFIRMED".equals(status); }
    public boolean isCancelled() { return "CANCELLED".equals(status); }
    public boolean isCompleted() { return "COMPLETED".equals(status); }
    public boolean isPending() { return "Chờ xác nhận".equals(status); }
    public double getTotalPrice() { return this.totalAmount; }
    public int getTotalPeople() { return this.adultCount + this.childCount; }

    @Override
    public String toString() {
        return "BookingLink{"
                + "bookingId='" + bookingId + '\''
                + ", customerHandle='" + customerHandle + '\''
                + ", tourHandle='" + tourHandle + '\''
                + ", status='" + status + '\''
                + ", totalParticipants=" + getTotalParticipants()
                + '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BookingLink booking = (BookingLink) o;
        return bookingId != null ? bookingId.equals(booking.bookingId) : booking.bookingId == null;
    }

    @Override
    public int hashCode() {
        return bookingId != null ? bookingId.hashCode() : 0;
    }
}