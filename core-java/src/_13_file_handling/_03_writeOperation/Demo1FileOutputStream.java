package _13_file_handling._03_writeOperation;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class Demo1FileOutputStream {
    public static void main(String[] args) throws IOException {
        File file = new File("abc.txt");
        FileOutputStream fos = new FileOutputStream(file);
        fos.write("Hello World".getBytes());
        fos.close();
        System.out.println("write operation complete");
    }
}
