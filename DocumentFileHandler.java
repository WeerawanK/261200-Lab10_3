// Handler สำหรับจัดการไฟล์ประเภท document

public class DocumentFileHandler implements Handler {

    private Handler nextHandler; // handler ตัวถัดไป
    private String name;

    public DocumentFileHandler(String name) {
        this.name = name;
    }

    // กำหนด handler ตัวถัดไปใน chain
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    // ตรวจสอบประเภทไฟล์
    public void process(File file) {

        if (file.getFileType().equalsIgnoreCase("document")) {
            // ถ้าเป็น document ให้จัดการที่ handler นี้
            System.out.println(name + " processed document file: " + file.getFileName());
        }
        else if (nextHandler != null) {
            // ถ้าไม่ใช่ ส่งต่อไป handler ถัดไป
            nextHandler.process(file);
        }
        else {
            // กรณีไม่มี handler ที่รองรับไฟล์ประเภทนี้
            System.out.println("No handler found for: " + file.getFileName());
        }

    }
}