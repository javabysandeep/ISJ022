package _13_file_handling._02_readOperation;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Demo3FileReader {
    public static void main(String[] args) throws IOException {
        File file = new File("C:\\Work\\ISJ022\\core-java\\src\\_12_multithreading\\Demo8.java");
        FileReader fileReader = new FileReader(file);
        int value = fileReader.read();
        while (value != -1) {
            System.out.print((char) value);
            value = fileReader.read();
        }
        fileReader.close();
    }
}
