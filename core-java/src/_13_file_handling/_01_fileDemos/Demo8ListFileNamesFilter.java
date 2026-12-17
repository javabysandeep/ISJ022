package _13_file_handling._01_fileDemos;

import java.io.File;
import java.io.FilenameFilter;

public class Demo8ListFileNamesFilter {
    public static void main(String[] args) {
        File folder = new File("C:\\Work\\ISJ022\\core-java\\src\\_08_array");
        FilenameFilter filter = (dir, name) -> name.startsWith("Demo1");
        String[] fileNameList = folder.list(filter);
        for (String fileName : fileNameList) {
            System.out.println(fileName);
        }
    }
}
