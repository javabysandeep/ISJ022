package _13_file_handling._03_writeOperation;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Demo3FileWriter {
    public static void main(String[] args) throws IOException {
        File file = new File("abc.txt");
        FileWriter fileWriter = new FileWriter(file, true);
        fileWriter.write("Good afternoon");
        fileWriter.close();
        System.out.println("write operation complete");
    }
}
