package main;

import dao.StudentDAO;
import model.Student;

import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();

        // 1. Create Table
        System.out.println("--- Creating Table ---");
        dao.createTable();

        // 2. Insert Records
        System.out.println("\n--- Inserting Records ---");
        dao.insertStudent(new Student(1, "Alice", "CSE", 85.0, 2024, 6));
        dao.insertStudent(new Student(2, "Bob", "CSE", 75.0, 2025, 4));
        dao.insertStudent(new Student(3, "Charlie", "Civil", 65.0, 2024, 8));
        dao.insertStudent(new Student(4, "David", "Civil", 70.0, 2023, 8));
        dao.insertStudent(new Student(5, "Eve", "EC", 88.0, 2025, 7));
        dao.insertStudent(new Student(6, "Frank", "EC", 90.0, 2025, 7));
        dao.insertStudent(new Student(7, "Grace", "EC", 82.0, 2024, 6));

        // 3. Increase 5% to percentage of all Students whose branch is CSE
        System.out.println("\n--- Updating CSE Percentages ---");
        dao.updateCSEPercentage();

        // 4. Delete of all Students whose records whose year of passing is 2024 and branch is Civil
        System.out.println("\n--- Deleting Civil 2024 Students ---");
        dao.deleteCivil2024();

        // 5. Display records of all Students whose semester is 7 and branch is EC
        System.out.println("\n--- Displaying EC Students in Semester 7 ---");
        List<Student> ecStudents = dao.getECStudentsSem7();
        if (ecStudents.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : ecStudents) {
                System.out.println(s);
            }
        }
    }
}
