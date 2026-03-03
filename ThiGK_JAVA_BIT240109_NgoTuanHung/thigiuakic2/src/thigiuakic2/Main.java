package thigiuakic2;

import java.util.*;

public class Main {

    public static double CalculateAverageGpa(List<Student> students) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException("Loi khi xu ly", e);
        }

        return students.stream()
                       .mapToDouble(Student::getGpa)
                       .average()
                       .orElse(0.0);
    }

    public static void main(String[] args) {

        StudentManager<Student> mana = new StudentManager<>();

        mana.add(new Student("BIT240109", "Ngo Tuan Hung", 3.0));
        mana.add(new Student("BIT248887", "Nguyen Van A", 2.0));
        mana.add(new Student("BIT276678", "Tran Van B", 3.5));
        mana.add(new Student("BIT227373", "Nguyen Thi C", 2.5));

        System.out.println("Danh sach sinh vien:");
        mana.getAll().forEach(System.out::println);

        double avg = CalculateAverageGpa(mana.getAll());
        System.out.println("\nGPA trung binh: " + avg);
    }
}