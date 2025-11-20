/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author ADMIN
 */
package models; // Đặt nó vào gói POJO của bạn

import java.io.Serializable;
import org.hypergraphdb.HGHandle;
import org.hypergraphdb.HGLink;

/**
 * Hyperedge cho Hậu cần Tour.
 * Kết nối 3 đối tượng: Tour, Vehicle, và Hotel.
 */
public class TourLogisticsLink implements HGLink, Serializable {

    private static final long serialVersionUID = 1L;

    // --- Ba đầu của liên kết (TARGETS) ---
    private HGHandle tourHandle;    // Target 0 (Tour được cấu hình)
    private HGHandle vehicleHandle; // Target 1 (Xe được sử dụng)
    private HGHandle hotelHandle;   // Target 2 (Khách sạn được sử dụng)

    // --- Dữ liệu riêng (nếu cần) ---
    private String ghiChu; 
    private String tenNguoiLap; // Tên Admin/Nhân viên cấu hình link này

    // --- Constructor ---
    public TourLogisticsLink() { } // Constructor rỗng BẮT BUỘC

    public TourLogisticsLink(HGHandle tourHandle, HGHandle vehicleHandle, HGHandle hotelHandle) {
        this.tourHandle = tourHandle;
        this.vehicleHandle = vehicleHandle;
        this.hotelHandle = hotelHandle;
    }
    
    // --- Getters & Setters cho các Handles ---
    public HGHandle getTourHandle() { return tourHandle; }
    public void setTourHandle(HGHandle tourHandle) { this.tourHandle = tourHandle; }
    public HGHandle getVehicleHandle() { return vehicleHandle; }
    public void setVehicleHandle(HGHandle vehicleHandle) { this.vehicleHandle = vehicleHandle; }
    public HGHandle getHotelHandle() { return hotelHandle; }
    public void setHotelHandle(HGHandle hotelHandle) { this.hotelHandle = hotelHandle; }
    public String getGhiChu() { return ghiChu; }
    public void setGhiChu(String ghiChu) { this.ghiChu = ghiChu; }

    
    // ==================== HÀM BẮT BUỘC CỦA HGLink ====================
    
    @Override
    public int getArity() {
        // Trả về 3, vì nó kết nối 3 đối tượng
        return 3;
    }

    @Override
    public HGHandle getTargetAt(int i) {
        switch (i) {
            case 0: return tourHandle;
            case 1: return vehicleHandle;
            case 2: return hotelHandle;
            default: throw new IndexOutOfBoundsException("Link này chỉ có bậc 3 (Target 0, 1, 2).");
        }
    }

    @Override
    public void notifyTargetHandleUpdate(int i, HGHandle handle) {
        switch (i) {
            case 0: this.tourHandle = handle; break;
            case 1: this.vehicleHandle = handle; break;
            case 2: this.hotelHandle = handle; break;
        }
    }

    @Override
    public void notifyTargetRemoved(int i) {
        // Logic xử lý khi một trong các Node bị xóa
        this.ghiChu = "CẢNH BÁO: 1 thành phần hậu cần đã bị xóa! Cần cấu hình lại Tour.";
    }
}
