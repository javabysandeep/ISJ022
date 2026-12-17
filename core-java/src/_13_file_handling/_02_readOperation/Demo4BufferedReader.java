package _13_file_handling._02_readOperation;

import java.io.*;

public class Demo4BufferedReader {
    public static void main(String[] args) throws IOException {
        File file = new File("C:\\Work\\ISJ022\\core-java\\src\\_12_multithreading\\Demo8.java");
        FileReader fileReader = new FileReader(file);
        BufferedReader bufferedReader = new BufferedReader(fileReader);
        int value = bufferedReader.read();
        while (value != -1) {
            System.out.print((char) value);
            value = bufferedReader.read();
        }
        bufferedReader.close();
        fileReader.close();
    }
}
