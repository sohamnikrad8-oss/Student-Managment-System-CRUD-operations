package com.sms.service;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

import java.util.List;
import java.util.Scanner;

public class StudentService {

    StudentDAO dao = new StudentDAO();
    Scanner sc = new Scanner(System.in);

    // Add student
    public void addStudent() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();
        sc.nextLine(); // clear buffer

        Student s = new Student(name, age, marks);

        if (dao.addStudent(s)) {
            System.out.println("✔ Student added successfully!");
        } else {
            System.out.println("❌ Failed to add student.");
        }
    }

    // Update student
    public void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new Name: ");
        String name = sc.nextLine();

        System.out.print("Enter new Age: ");
        int age = sc.nextInt();

        System.out.print("Enter new Marks: ");
        int marks = sc.nextInt();
        sc.nextLine();

        Student s = new Student(id, name, age, marks);

        if (dao.updateStudent(s)) {
            System.out.println("✔ Student updated successfully!");
        } else {
            System.out.println("❌ Failed to update student.");
        }
    }

    // Delete student
    public void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (dao.deleteStudent(id)) {
            System.out.println("✔ Student deleted successfully!");
        } else {
            System.out.println("❌ Failed to delete student.");
        }
    }

    // Display all students
    public void showAllStudents() {
        List<Student> list = dao.getAllStudents();

        if (list.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : list) {
            System.out.println(s);
        }
    }

    // Search student by name
    public void searchStudent() {
        System.out.print("Enter name to search: ");
        String name = sc.nextLine();

        Student s = dao.searchStudent(name);

        if (s != null) {
            System.out.println("FOUND: " + s);
        } else {
            System.out.println("❌ No student found with that name.");
        }
    }
}
