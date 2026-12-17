package _13_file_handling._04_serialization;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Demo1Serialization {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Student student = new Student(1, "ankit", "admin", "admin");
        File file = new File("student_data.txt");
        FileOutputStream fos = new FileOutputStream(file);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(student);
        oos.close();
        fos.close();
        System.out.println("object saved");
    }
}
