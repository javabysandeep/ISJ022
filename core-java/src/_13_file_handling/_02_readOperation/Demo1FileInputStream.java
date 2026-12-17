package _13_file_handling._02_readOperation;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class Demo1FileInputStream {
    public static void main(String[] args) throws IOException {
        File file = new File("C:\\Work\\ISJ022\\core-java\\src\\_12_multithreading\\Demo8.java");
        FileInputStream fis = new FileInputStream(file);
        int value = fis.read();
        while (value != -1) {
            System.out.print((char) value);
            value = fis.read();
        }
        fis.close();
    }
}
