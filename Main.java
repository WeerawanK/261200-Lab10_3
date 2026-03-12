public class Main {

    public static void main(String[] args) {

        // สร้าง handler แต่ละประเภท
        Handler textHandler = new TextFileHandler("Text Handler");
        Handler documentHandler = new DocumentFileHandler("Document Handler");
        Handler imageHandler = new ImageFileHandler("Image Handler");

        // เชื่อม chain ตามลำดับ
        // Text -> Document -> Image
        textHandler.setNextHandler(documentHandler);
        documentHandler.setNextHandler(imageHandler);

        // สร้างไฟล์ตัวอย่างสำหรับทดสอบ
        File textFile = new File("README.txt", "text", "/home/docs");
        File docFile = new File("Document.doc", "document", "/home/docs");
        File imageFile = new File("Picture.jpg", "image", "/home/images");
        File audioFile = new File("Song.mp3", "audio", "/home/audio");

        // เริ่มส่งไฟล์เข้าที่ handler ตัวแรก

        System.out.println("Processing text file:");
        textHandler.process(textFile);

        System.out.println("Processing document file:");
        textHandler.process(docFile);

        System.out.println("Processing image file:");
        textHandler.process(imageFile);

        System.out.println("Processing audio file:");
        textHandler.process(audioFile);

    }
}