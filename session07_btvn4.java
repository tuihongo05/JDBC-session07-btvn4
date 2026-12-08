package session07_btvn4;

import java.util.Scanner;

public class session07_btvn4 {
    public static void main(String[] args) {
        // Tao may nhap
        Scanner sc = new Scanner(System.in);

        // Tao mang luu thong tin sinh vien
        Student[] studentArray = new Student[4];

        // Tao danh sach sinh vien
        studentArray[0] = new Student("Bob", 21, "A1", 7.0);
        studentArray[1] = new Student("David", 22, "A2", 6.5);
        studentArray[2] = new Student("Alice", 20, "A2", 8.5);
        studentArray[3] = new Student("Eve", 20, "A1", 8.0);

        System.out.print("Nhap diem min: ");
        double min = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap diem max: ");
        double max = Double.parseDouble(sc.nextLine());

        // Hien thi danh sach sinh vien tu min den max
        System.out.println("Danh sach sinh vien co diem trung binh tu "+ min + " den "+ max + ":");
        for (Student student : studentArray) {
            if (student.getAvgScore() >= min && student.getAvgScore() <= max) {
                System.out.println(student);
            }
        }

        // Dong may nhap
        sc.close();
    }
}
