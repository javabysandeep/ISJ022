package _13_file_handling._01_fileDemos;

import java.io.File;

public class Demo6Paths {
    public static void main(String[] args) {
        File file = new File("abc.txt");
        System.out.println("relative path : "+file.getPath());
        System.out.println("absolute path : "+file.getAbsolutePath());

        System.out.println(file.exists());
    }
}
