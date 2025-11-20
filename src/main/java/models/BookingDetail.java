package models;

import java.io.Serializable;
import java.util.Date;
import org.hypergraphdb.HGHandle; // <-- Bắt buộc phải thêm

/**
 * Model Chi tiết hành khách - Là một Node (Atom)
 */
public class BookingDetail implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String detailId; 
    
    // --- KHÓA NGOẠI (Foreign Key) được thay bằng Handle ---
    private HGHandle bookingHandle; // ID của đối tượng BookingLink
    
    // --- Các thuộc tính khác (GIỮ NGUYÊN) ---
    private String passengerName;
    private String passengerType; 
    private Date dateOfBirth; 
    private String gender; 
    private String idCard; 
    private String specialRequests; 
    
    // Constructors
    public BookingDetail() {}
    
    // Constructor đơn giản (đã sửa kiểu tham số)
    public BookingDetail(String detailId, HGHandle bookingHandle, 
                         String passengerName, String passengerType) {
        this.detailId = detailId;
        this.bookingHandle = bookingHandle; // <-- Lưu Handle ở đây
        this.passengerName = passengerName;
        this.passengerType = passengerType;
    }
    
    // Constructor đầy đủ (đã sửa kiểu tham số)
    public BookingDetail(String detailId, HGHandle bookingHandle, 
                         String passengerName, String passengerType,
                         Date dateOfBirth, String gender, String idCard) {
        this.detailId = detailId;
        this.bookingHandle = bookingHandle; // <-- Lưu Handle ở đây
        this.passengerName = passengerName;
        this.passengerType = passengerType;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.idCard = idCard;
    }
    
    // ==================== GETTERS and SETTERS ====================
    
    // ✅ Handle Getters/Setters
    public HGHandle getBookingHandle() { return bookingHandle; }
    public void setBookingHandle(HGHandle bookingHandle) { this.bookingHandle = bookingHandle; }
    
    // (Giữ nguyên các Getters/Setters khác của bạn)
    public String getDetailId() { return detailId; }
    public void setDetailId(String detailId) { this.detailId = detailId; }
    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    public String getPassengerType() { return passengerType; }
    public void setPassengerType(String passengerType) { this.passengerType = passengerType; }
    public Date getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(Date dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }
    public String getSpecialRequests() { return specialRequests; }
    public void setSpecialRequests(String specialRequests) { this.specialRequests = specialRequests; }

    @Override
    public String toString() {
        return "BookingDetail{" +
                "detailId='" + detailId + '\'' +
                ", bookingHandle='" + bookingHandle + '\'' + // Sửa để hiển thị Handle
                ", passengerName='" + passengerName + '\'' +
                ", passengerType='" + passengerType + '\'' +
                '}';
    }
}