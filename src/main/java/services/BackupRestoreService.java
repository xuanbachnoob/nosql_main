package services;

import database.HyperGraphDBManager;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.zip.*;

/**
 * Service Backup và Restore Database
 */
public class BackupRestoreService {
    
    private static final String DB_PATH = "./tourdb";
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
    private HyperGraphDBManager dbManager;
    
    public BackupRestoreService() {
        this.dbManager = HyperGraphDBManager.getInstance();
    }
    
    /**
     * Backup database thành file ZIP
     * ✅ ĐÓNG DATABASE TRƯỚC → BACKUP → MỞ LẠI
     */
    public boolean backupDatabase(String destinationPath, String description) throws Exception {
        File dbDir = new File(DB_PATH);
        
        if (!dbDir.exists() || !dbDir.isDirectory()) {
            throw new Exception("Database không tồn tại: " + DB_PATH);
        }
        
        System.out.println("🔄 Bắt đầu backup database...");
        System.out.println("📁 Nguồn: " + dbDir.getAbsolutePath());
        System.out.println("💾 Đích: " + destinationPath);
        
        boolean wasOpen = dbManager.isDatabaseOpen();
        
        try {
            // ✅ BƯỚC 1: ĐÓNG DATABASE
            if (wasOpen) {
                System.out.println("⚠️ Đóng database để backup...");
                dbManager.closeDatabase();
                
                // Đợi để đảm bảo file được release
                Thread.sleep(1500);
                System.out.println("✅ Database đã đóng");
            }
            
            // ✅ BƯỚC 2: BACKUP
            System.out.println("📦 Đang nén database...");
            
            // Đảm bảo file có đuôi .zip
            if (!destinationPath.toLowerCase().endsWith(".zip")) {
                destinationPath += ".zip";
            }
            
            // Tạo thư mục cha nếu chưa có
            File destFile = new File(destinationPath);
            File parentDir = destFile.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
            }
            
            // Tạo file ZIP
            try (FileOutputStream fos = new FileOutputStream(destinationPath);
                 ZipOutputStream zos = new ZipOutputStream(fos)) {
                
                // Zip thư mục database
                zipDirectory(dbDir, dbDir.getName(), zos);
                
                // Thêm file metadata
                String metadata = createMetadata(description);
                ZipEntry metaEntry = new ZipEntry("backup_info.txt");
                zos.putNextEntry(metaEntry);
                zos.write(metadata.getBytes("UTF-8"));
                zos.closeEntry();
            }
            
            System.out.println("✅ Backup thành công!");
            System.out.println("📄 Kích thước: " + formatFileSize(destFile.length()));
            
            return true;
            
        } finally {
            // ✅ BƯỚC 3: MỞ LẠI DATABASE
            if (wasOpen) {
                System.out.println("🔓 Đang mở lại database...");
                try {
                    Thread.sleep(500);
                    dbManager.reopenDatabase();
                    System.out.println("✅ Đã mở lại database");
                } catch (Exception e) {
                    System.err.println("❌ LỖI NGHIÊM TRỌNG: Không thể mở lại database!");
                    System.err.println("⚠️ VUI LÒNG KHỞI ĐỘNG LẠI ỨNG DỤNG!");
                    e.printStackTrace();
                    throw new Exception("Backup thành công nhưng không thể mở lại database.\n\n" +
                                      "⚠️ VUI LÒNG KHỞI ĐỘNG LẠI ỨNG DỤNG!");
                }
            }
        }
    }
    
    /**
     * Zip một thư mục đệ quy
     */
    private void zipDirectory(File folder, String parentFolder, ZipOutputStream zos) throws IOException {
        File[] files = folder.listFiles();
        
        if (files == null) {
            return;
        }
        
        for (File file : files) {
            // Bỏ qua file lock của HyperGraphDB
            if (file.getName().equals("je.lck")) {
                System.out.println("⚠️ Bỏ qua file lock: " + file.getName());
                continue;
            }
            
            if (file.isDirectory()) {
                zipDirectory(file, parentFolder + File.separator + file.getName(), zos);
                continue;
            }
            
            try {
                String zipEntryName = parentFolder + File.separator + file.getName();
                ZipEntry zipEntry = new ZipEntry(zipEntryName);
                zos.putNextEntry(zipEntry);
                
                try (FileInputStream fis = new FileInputStream(file)) {
                    byte[] buffer = new byte[8192];
                    int length;
                    while ((length = fis.read(buffer)) > 0) {
                        zos.write(buffer, 0, length);
                    }
                }
                
                zos.closeEntry();
                
            } catch (IOException e) {
                System.err.println("⚠️ Lỗi khi backup file: " + file.getName() + " - " + e.getMessage());
                // Tiếp tục với file khác
            }
        }
    }
    
    /**
     * Tạo metadata cho backup
     */
    private String createMetadata(String description) {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("  TOUR MANAGEMENT SYSTEM BACKUP\n");
        sb.append("=========================================\n\n");
        sb.append("Backup Date: ").append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())).append("\n");
        sb.append("User: ").append(System.getProperty("user.name")).append("\n");
        sb.append("Database Path: ").append(DB_PATH).append("\n");
        sb.append("Description: ").append(description != null && !description.isEmpty() ? description : "N/A").append("\n");
        sb.append("Java Version: ").append(System.getProperty("java.version")).append("\n");
        sb.append("OS: ").append(System.getProperty("os.name")).append(" ").append(System.getProperty("os.version")).append("\n");
        sb.append("\n=========================================\n");
        
        return sb.toString();
    }
    
    /**
     * Restore database từ file ZIP
     */
    public boolean restoreDatabase(String backupFilePath) throws Exception {
        File backupFile = new File(backupFilePath);
        
        if (!backupFile.exists() || !backupFile.isFile()) {
            throw new Exception("File backup không tồn tại: " + backupFilePath);
        }
        
        if (!backupFilePath.toLowerCase().endsWith(".zip")) {
            throw new Exception("File phải có định dạng .zip");
        }
        
        System.out.println("🔄 Bắt đầu restore database...");
        System.out.println("📁 Từ: " + backupFile.getAbsolutePath());
        System.out.println("💾 Đến: " + DB_PATH);
        
        // ✅ ĐÓNG DATABASE
        System.out.println("⚠️ Đóng database...");
        dbManager.closeDatabase();
        Thread.sleep(1000);
        
        // Xóa database cũ
        File dbDir = new File(DB_PATH);
        if (dbDir.exists()) {
            System.out.println("🗑️ Xóa database cũ...");
            deleteDirectory(dbDir);
        }
        
        // Unzip file backup
        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(backupFile))) {
            ZipEntry zipEntry = zis.getNextEntry();
            
            while (zipEntry != null) {
                String fileName = zipEntry.getName();
                
                // Bỏ qua file metadata
                if (fileName.equals("backup_info.txt")) {
                    zis.closeEntry();
                    zipEntry = zis.getNextEntry();
                    continue;
                }
                
                // Tạo file/folder
                File newFile = new File(fileName);
                
                if (zipEntry.isDirectory()) {
                    newFile.mkdirs();
                } else {
                    // Tạo parent directories
                    File parent = newFile.getParentFile();
                    if (parent != null) {
                        parent.mkdirs();
                    }
                    
                    // Ghi file
                    try (FileOutputStream fos = new FileOutputStream(newFile)) {
                        byte[] buffer = new byte[8192];
                        int length;
                        while ((length = zis.read(buffer)) > 0) {
                            fos.write(buffer, 0, length);
                        }
                    }
                }
                
                zis.closeEntry();
                zipEntry = zis.getNextEntry();
            }
        }
        
        System.out.println("✅ Restore thành công!");
        System.out.println("⚠️ VUI LÒNG KHỞI ĐỘNG LẠI ỨNG DỤNG!");
        
        return true;
    }
    
    /**
     * Xóa thư mục đệ quy
     */
    private void deleteDirectory(File directory) throws IOException {
        if (directory.isDirectory()) {
            File[] files = directory.listFiles();
            if (files != null) {
                for (File file : files) {
                    deleteDirectory(file);
                }
            }
        }
        
        if (!directory.delete()) {
            throw new IOException("Không thể xóa: " + directory.getAbsolutePath());
        }
    }
    
    /**
     * Đọc metadata từ file backup
     */
    public String readBackupMetadata(String backupFilePath) {
        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(backupFilePath))) {
            ZipEntry zipEntry;
            
            while ((zipEntry = zis.getNextEntry()) != null) {
                if (zipEntry.getName().equals("backup_info.txt")) {
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    byte[] buffer = new byte[1024];
                    int length;
                    
                    while ((length = zis.read(buffer)) > 0) {
                        baos.write(buffer, 0, length);
                    }
                    
                    return baos.toString("UTF-8");
                }
                zis.closeEntry();
            }
        } catch (Exception e) {
            System.err.println("⚠️ Không đọc được metadata: " + e.getMessage());
        }
        
        return "Không có thông tin";
    }
    
    /**
     * Tạo tên file backup mặc định
     */
    public String generateDefaultBackupFileName() {
        String timestamp = dateFormat.format(new Date());
        return "backup_tourdb_" + timestamp + ".zip";
    }
    
    /**
     * Format kích thước file
     */
    private String formatFileSize(long size) {
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.2f KB", size / 1024.0);
        } else if (size < 1024 * 1024 * 1024) {
            return String.format("%.2f MB", size / (1024.0 * 1024.0));
        } else {
            return String.format("%.2f GB", size / (1024.0 * 1024.0 * 1024.0));
        }
    }
}