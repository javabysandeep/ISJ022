package _13_file_handling._01_fileDemos;

import java.io.File;
import java.io.IOException;

public class Demo2CreateNewFolder {
    public static void main(String[] args) throws IOException {
        File folder = new File("17122026");
        System.out.println("is folder created : " + folder.mkdir());
    }

}
