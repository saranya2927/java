import java.io.*;

public class BufferedOutputExample {
    public static void main(String[] args) {
        try {
            FileOutputStream fout = new FileOutputStream("D:\\testout.txt");
            BufferedOutputStream bout = new BufferedOutputStream(fout);

            String s = "Hello Java Buffered Stream";
            byte b[] = s.getBytes();

            bout.write(b);
            bout.flush();
            bout.close();
            fout.close();

            System.out.println("Data written successfully");
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}