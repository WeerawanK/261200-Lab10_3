// Handler สำหรับจัดการไฟล์ประเภท text
// ถ้าไฟล์ที่ส่งเข้ามาไม่ใช่ text จะส่งต่อไปยัง handler ตัวถัดไป

public class TextFileHandler implements Handler {

    private Handler nextHandler; // เก็บ handler ตัวถัดไปใน chain
    private String name; // ชื่อของ handler

    // constructor
    public TextFileHandler(String name) {
        this.name = name;
    }

    // ใช้กำหนด handler ตัวถัดไป
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    // ตรวจสอบว่าไฟล์เป็นประเภท text หรือไม่
    public void process(File file) {

        if (file.getFileType().equalsIgnoreCase("text")) {
            // ถ้าใช่ ให้ handler ตัวนี้จัดการ
            System.out.println(name + " processed text file: " + file.getFileName());
        }
        else if (nextHandler != null) {
            // ถ้าไม่ใช่ ให้ส่งต่อไป handler ถัดไป
            nextHandler.process(file);
        }
        else {
            // ถ้าไม่มี handler ตัวถัดไปแล้ว
            System.out.println("No handler found for: " + file.getFileName());
        }

    }
}