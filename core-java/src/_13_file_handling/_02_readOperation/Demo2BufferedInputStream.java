package _13_file_handling._02_readOperation;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class Demo2BufferedInputStream {
    public static void main(String[] args) throws IOException {
        File file = new File("C:\\Work\\ISJ022\\core-java\\src\\_12_multithreading\\Demo8.java");
        FileInputStream fis = new FileInputStream(file);
        BufferedInputStream bis = new BufferedInputStream(fis);
        int value = bis.read();
        while (value != -1) {
            System.out.print((char) value);
            value = bis.read();
        }
        bis.close();
        fis.close();
    }
}
