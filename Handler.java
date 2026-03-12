// Interface สำหรับกำหนดรูปแบบของ Handler ทุกตัวใน Chain
// Handler แต่ละตัวต้องสามารถกำหนดตัวถัดไป และต้องมี method สำหรับประมวลผลไฟล์

public interface Handler {

    // ใช้สำหรับกำหนด handler ตัวถัดไปใน chain
    void setNextHandler(Handler nextHandler);

    // method สำหรับรับไฟล์เข้ามาแล้วตรวจสอบว่าจะจัดการเองหรือส่งต่อ
    void process(File file);

}