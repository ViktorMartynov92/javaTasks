package MyTest;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class InPutAndOutPut {
    public static void main(String[] args) {
        String src = "C:\\JavaTest\\first.txt";
        String dest = "C:\\JavaTest\\second.txt";

        try (FileInputStream inputStream = new FileInputStream(src);
             FileOutputStream outputStream = new FileOutputStream(dest)) {

            byte[] buffer = new byte[1024];
            int bytesRead;


            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            System.out.println("file copied successfully");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}