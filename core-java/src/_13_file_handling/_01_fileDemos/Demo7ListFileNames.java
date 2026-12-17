package _13_file_handling._01_fileDemos;

import java.io.File;

public class Demo7ListFileNames {
    public static void main(String[] args) {
        File folder = new File("C:\\Work\\ISJ022\\core-java\\src\\_08_array");
        String[] fileNameList = folder.list();
        for (String fileName : fileNameList) {
            System.out.println(fileName);
        }
    }
}
