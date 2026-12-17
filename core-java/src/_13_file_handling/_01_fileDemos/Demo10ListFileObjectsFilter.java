package _13_file_handling._01_fileDemos;

import java.io.File;
import java.io.FileFilter;

public class Demo10ListFileObjectsFilter {
    public static void main(String[] args) {
        File folder = new File("C:\\Work\\ISJ022\\core-java\\src\\_08_array");
        FileFilter filter = (pathname) -> pathname.length() > 500;
        File[] fileList = folder.listFiles(filter);
        for (File file : fileList) {
            System.out.println(file.getName() + ":" + file.length());
        }
    }
}
