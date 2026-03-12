// Handler สำหรับจัดการไฟล์ประเภท image

public class ImageFileHandler implements Handler {

    private Handler nextHandler; // handler ตัวถัดไปใน chain
    private String name;

    public ImageFileHandler(String name) {
        this.name = name;
    }

    // ใช้กำหนด handler ตัวถัดไป
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    // method สำหรับตรวจสอบและจัดการไฟล์
    public void process(File file) {

        if (file.getFileType().equalsIgnoreCase("image")) {
            // ถ้าเป็น image ให้ handler นี้จัดการ
            System.out.println(name + " processed image file: " + file.getFileName());
        }
        else if (nextHandler != null) {
            // ถ้าไม่ใช่ ส่งต่อไป handler ตัวถัดไป
            nextHandler.process(file);
        }
        else {
            // ไม่มี handler ที่รองรับไฟล์ประเภทนี้
            System.out.println("No handler found for: " + file.getFileName());
        }

    }
}