package _13_file_handling._01_fileDemos;

import java.io.File;
import java.io.IOException;

public class Demo4DeleteFile {
    public static void main(String[] args) throws IOException {
        File file = new File("student_details.txt");
        file.delete();
        System.out.println("file deleted");
    }

}
