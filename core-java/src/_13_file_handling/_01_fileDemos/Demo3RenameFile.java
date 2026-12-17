package _13_file_handling._01_fileDemos;

import java.io.File;
import java.io.IOException;

public class Demo3RenameFile {
    public static void main(String[] args) throws IOException {
        File file = new File("abc.txt");
        file.renameTo(new File("student_details.txt"));
        System.out.println(file.getName());
    }

}
