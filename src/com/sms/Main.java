package com.sms;

import com.sms.service.StudentService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        StudentService service = new StudentService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Show All Students");
            System.out.println("5. Search Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    service.addStudent();
                    break;

                case 2:
                    service.updateStudent();
                    break;

                case 3:
                    service.deleteStudent();
                    break;

                case 4:
                    service.showAllStudents();
                    break;

                case 5:
                    service.searchStudent();
                    break;

                case 6:
                    System.out.println("Thank you! Exiting...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }
}
