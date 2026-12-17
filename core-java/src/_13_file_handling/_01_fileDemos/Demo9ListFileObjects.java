package _13_file_handling._01_fileDemos;

import java.io.File;

public class Demo9ListFileObjects {
    public static void main(String[] args) {
        File folder = new File("C:\\Work\\ISJ022\\core-java\\src\\_08_array");
        File[] fileList = folder.listFiles();
        for (File file : fileList) {
            System.out.println(file.getName() + ":" + file.length());
        }
    }
}
