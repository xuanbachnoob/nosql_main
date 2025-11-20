package services;

import models.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Service Export và Import dữ liệu ra Excel
 */
public class ExportImportService {
    
    private TourService tourService;
    private CustomerService customerService;
    private BookingService bookingService;
    private SimpleDateFormat dateFormat;
    
    public ExportImportService() {
        this.tourService = new TourService();
        this.customerService = new CustomerService();
        this.bookingService = new BookingService();
        this.dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    }
    
    /**
     * Export Tours ra Excel
     */
    public boolean exportTours(String filePath) {
        try {
            List<Tour> tours = tourService.getAllTours();
            
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Tours");
            
            // Header
            Row headerRow = sheet.createRow(0);
            String[] headers = {
                "Mã Tour", "Tên Tour", "Điểm đến", "Thời gian", 
                "Ngày đi", "Ngày về", "Giá NL", "Giá TE", "Giá EB",
                "Số chỗ tối đa", "Đã đặt", "Trạng thái", "Mô tả"
            };
            
            CellStyle headerStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            headerStyle.setFont(font);
            headerStyle.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
                sheet.setColumnWidth(i, 4000);
            }
            
            // Data
            int rowNum = 1;
            for (Tour tour : tours) {
                Row row = sheet.createRow(rowNum++);
                
                row.createCell(0).setCellValue(tour.getTourId());
                row.createCell(1).setCellValue(tour.getTourName());
                row.createCell(2).setCellValue(tour.getDestination());
                row.createCell(3).setCellValue(tour.getDuration());
                row.createCell(4).setCellValue(tour.getDepartureDate() != null ? dateFormat.format(tour.getDepartureDate()) : "");
                row.createCell(5).setCellValue(tour.getReturnDate() != null ? dateFormat.format(tour.getReturnDate()) : "");
                row.createCell(6).setCellValue(tour.getPriceAdult());
                row.createCell(7).setCellValue(tour.getPriceChild());
                row.createCell(8).setCellValue(tour.getPriceInfant());
                row.createCell(9).setCellValue(tour.getMaxParticipants());
                row.createCell(10).setCellValue(tour.getCurrentParticipants());
                row.createCell(11).setCellValue(tour.getStatus());
                row.createCell(12).setCellValue(tour.getDescription() != null ? tour.getDescription() : "");
            }
            
            // Write to file
            try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
                workbook.write(fileOut);
            }
            
            workbook.close();
            
            System.out.println("✅ Export " + tours.size() + " tours thành công: " + filePath);
            return true;
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi export tours: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Export Customers ra Excel
     */
    public boolean exportCustomers(String filePath) {
        try {
            List<Customer> customers = customerService.getAllCustomers();
            
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Customers");
            
            // Header
            Row headerRow = sheet.createRow(0);
            String[] headers = {
                "Mã KH", "Username", "Họ tên", "SĐT", "Email", 
                "Địa chỉ", "Ngày sinh", "CMND", "Giới tính", 
                "Loại TK", "Điểm"
            };
            
            CellStyle headerStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            headerStyle.setFont(font);
            headerStyle.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
                sheet.setColumnWidth(i, 4000);
            }
            
            // Data
            int rowNum = 1;
            for (Customer customer : customers) {
                Row row = sheet.createRow(rowNum++);
                
                row.createCell(0).setCellValue(customer.getCustomerId());
                row.createCell(1).setCellValue(customer.getUsername() != null ? customer.getUsername() : "");
                row.createCell(2).setCellValue(customer.getFullName());
                row.createCell(3).setCellValue(customer.getPhone());
                row.createCell(4).setCellValue(customer.getEmail() != null ? customer.getEmail() : "");
                row.createCell(5).setCellValue(customer.getAddress() != null ? customer.getAddress() : "");
                row.createCell(6).setCellValue(customer.getDateOfBirth() != null ? dateFormat.format(customer.getDateOfBirth()) : "");
                row.createCell(7).setCellValue(customer.getIdCard() != null ? customer.getIdCard() : "");
                row.createCell(8).setCellValue(customer.getGender() != null ? customer.getGender() : "");
                row.createCell(9).setCellValue(customer.getAccountType() != null ? customer.getAccountType() : "");
                row.createCell(10).setCellValue(customer.getLoyaltyPoints());
            }
            
            // Write to file
            try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
                workbook.write(fileOut);
            }
            
            workbook.close();
            
            System.out.println("✅ Export " + customers.size() + " customers thành công: " + filePath);
            return true;
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi export customers: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Export Bookings ra Excel
     */
    public boolean exportBookings(String filePath) {
        try {
            List<Booking> bookings = bookingService.getAllBookings();
            
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Bookings");
            
            // Header
            Row headerRow = sheet.createRow(0);
            String[] headers = {
                "Mã Booking", "Mã Tour", "Mã KH", "Số người", 
                "Tổng tiền", "Trạng thái", "Ngày đặt", "Ghi chú"
            };
            
            CellStyle headerStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            headerStyle.setFont(font);
            headerStyle.setFillForegroundColor(IndexedColors.LIGHT_ORANGE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
                sheet.setColumnWidth(i, 4000);
            }
            
            // Data
            int rowNum = 1;
            for (Booking booking : bookings) {
                Row row = sheet.createRow(rowNum++);
                
                row.createCell(0).setCellValue(booking.getBookingId());
                row.createCell(1).setCellValue(booking.getTourId());
                row.createCell(2).setCellValue(booking.getCustomerId());
                row.createCell(3).setCellValue(booking.getNumberOfPeople());
                row.createCell(4).setCellValue(booking.getTotalAmount());
                row.createCell(5).setCellValue(booking.getStatus());
                row.createCell(6).setCellValue(booking.getBookingDate() != null ? dateFormat.format(booking.getBookingDate()) : "");
                row.createCell(7).setCellValue(booking.getSpecialRequests() != null ? booking.getSpecialRequests() : "");
            }
            
            // Write to file
            try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
                workbook.write(fileOut);
            }
            
            workbook.close();
            
            System.out.println("✅ Export " + bookings.size() + " bookings thành công: " + filePath);
            return true;
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi export bookings: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Import Tours từ Excel
     */
    public int importTours(String filePath) {
        int count = 0;
        
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {
            
            Sheet sheet = workbook.getSheetAt(0);
            
            // Skip header (row 0)
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                
                try {
                    Tour tour = new Tour();
                    
                    tour.setTourId(getCellValueAsString(row.getCell(0)));
                    tour.setTourName(getCellValueAsString(row.getCell(1)));
                    tour.setDestination(getCellValueAsString(row.getCell(2)));
                    tour.setDuration(getCellValueAsString(row.getCell(3)));
                    
                    // Parse dates
                    String depDate = getCellValueAsString(row.getCell(4));
                    if (!depDate.isEmpty()) {
                        tour.setDepartureDate(dateFormat.parse(depDate));
                    }
                    
                    String retDate = getCellValueAsString(row.getCell(5));
                    if (!retDate.isEmpty()) {
                        tour.setReturnDate(dateFormat.parse(retDate));
                    }
                    
                    tour.setPriceAdult(getCellValueAsDouble(row.getCell(6)));
                    tour.setPriceChild(getCellValueAsDouble(row.getCell(7)));
                    tour.setPriceInfant(getCellValueAsDouble(row.getCell(8)));
                    tour.setMaxParticipants(getCellValueAsInt(row.getCell(9)));
                    tour.setCurrentParticipants(getCellValueAsInt(row.getCell(10)));
                    tour.setStatus(getCellValueAsString(row.getCell(11)));
                    tour.setDescription(getCellValueAsString(row.getCell(12)));
                    tour.setCreatedAt(new Date());
                    
                    // Check if tour exists
                    Tour existing = tourService.findTourById(tour.getTourId());
                    if (existing != null) {
                        System.out.println("⚠️ Tour " + tour.getTourId() + " đã tồn tại, bỏ qua");
                        continue;
                    }
                    
                    tourService.addTour(tour);
                    count++;
                    
                } catch (Exception e) {
                    System.err.println("❌ Lỗi import row " + i + ": " + e.getMessage());
                }
            }
            
            System.out.println("✅ Import thành công " + count + " tours");
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi import tours: " + e.getMessage());
            e.printStackTrace();
        }
        
        return count;
    }
    
    /**
     * Import Customers từ Excel
     */
    public int importCustomers(String filePath) {
        int count = 0;
        
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {
            
            Sheet sheet = workbook.getSheetAt(0);
            
            // Skip header
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                
                try {
                    Customer customer = new Customer();
                    
                    customer.setCustomerId(getCellValueAsString(row.getCell(0)));
                    customer.setUsername(getCellValueAsString(row.getCell(1)));
                    customer.setPassword("123456");  // Default password
                    customer.setFullName(getCellValueAsString(row.getCell(2)));
                    customer.setPhone(getCellValueAsString(row.getCell(3)));
                    customer.setEmail(getCellValueAsString(row.getCell(4)));
                    customer.setAddress(getCellValueAsString(row.getCell(5)));
                    
                    String dobStr = getCellValueAsString(row.getCell(6));
                    if (!dobStr.isEmpty()) {
                        customer.setDateOfBirth(dateFormat.parse(dobStr));
                    }
                    
                    customer.setIdCard(getCellValueAsString(row.getCell(7)));
                    customer.setGender(getCellValueAsString(row.getCell(8)));
                    customer.setAccountType(getCellValueAsString(row.getCell(9)));
                    
                    // Check if customer exists
                    Customer existing = customerService.findCustomerById(customer.getCustomerId());
                    if (existing != null) {
                        System.out.println("⚠️ Customer " + customer.getCustomerId() + " đã tồn tại, bỏ qua");
                        continue;
                    }
                    
                    customerService.addCustomer(customer);
                    count++;
                    
                } catch (Exception e) {
                    System.err.println("❌ Lỗi import row " + i + ": " + e.getMessage());
                }
            }
            
            System.out.println("✅ Import thành công " + count + " customers");
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi import customers: " + e.getMessage());
            e.printStackTrace();
        }
        
        return count;
    }
    
    // Helper methods
    private String getCellValueAsString(Cell cell) {
        if (cell == null) return "";
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                return String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return "";
        }
    }
    
    private double getCellValueAsDouble(Cell cell) {
        if (cell == null) return 0;
        
        switch (cell.getCellType()) {
            case NUMERIC:
                return cell.getNumericCellValue();
            case STRING:
                try {
                    return Double.parseDouble(cell.getStringCellValue());
                } catch (NumberFormatException e) {
                    return 0;
                }
            default:
                return 0;
        }
    }
    
    private int getCellValueAsInt(Cell cell) {
        return (int) getCellValueAsDouble(cell);
    }
}