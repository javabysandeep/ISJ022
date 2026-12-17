package _13_file_handling._01_fileDemos;

import java.io.File;
import java.io.IOException;

public class Demo1CreateNewFile {
    public static void main(String[] args) throws IOException {
        File file = new File("abc.txt");
        System.out.println("is file created : " + file.createNewFile());
    }

}
