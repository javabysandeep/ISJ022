package _13_file_handling._03_writeOperation;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class Demo2BufferedOutputStream {
    public static void main(String[] args) throws IOException {
        File file = new File("abc.txt");
        FileOutputStream fos = new FileOutputStream(file, true);
        BufferedOutputStream bos = new BufferedOutputStream(fos);
        bos.write("Good morning".getBytes());
        bos.close();
        fos.close();
        System.out.println("write operation complete");
    }
}
