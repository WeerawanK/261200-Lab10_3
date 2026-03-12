// class File ใช้เก็บข้อมูลของไฟล์ที่ต้องการให้ Handler ตรวจสอบ
// ในที่นี้จะเก็บชื่อไฟล์ ประเภทไฟล์ และตำแหน่งที่อยู่ของไฟล์

public class File {

    private String fileName;
    private String fileType;
    private String filePath;

    // constructor สำหรับสร้าง object file
    public File(String fileName, String fileType, String filePath) {
        this.fileName = fileName;
        this.fileType = fileType;
        this.filePath = filePath;
    }

    // คืนค่าชื่อไฟล์
    public String getFileName() {
        return fileName;
    }

    // คืนค่าประเภทไฟล์
    public String getFileType() {
        return fileType;
    }

    // คืนค่า path ของไฟล์
    public String getFilePath() {
        return filePath;
    }
}