package _13_file_handling._01_fileDemos;

import java.io.File;

public class Demo5FilePermissions {
    public static void main(String[] args) {
        File file = new File("abc.txt");
        file.setWritable(false);
        System.out.println("file read only");
        System.out.println("file length = "+file.length());
    }
}
