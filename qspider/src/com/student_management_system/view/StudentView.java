package com.student_management_system.view;

import java.util.Scanner;
import com.student_management_system.controller.StudentController;
import com.student_management_system.dto.StudentDto;
import com.student_management_system.model.Student;
import com.student_management_system.utility.Students;

public class StudentView {

    private static Scanner scanner = new Scanner(System.in);
    private static StudentController studentController = new StudentController();

    public static void run() {
        boolean flag = true;

        while(flag) {
            System.out.println("1. Add Student");
            System.out.println("2. Get all Student");
            System.out.println("3. Get Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Go back");

            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    Student student = Students.readStudent(scanner);
                    studentController.saveStudent(student);
                    break;

                case 2:
                    Student[] students = studentController.getAllStudent();
                    Students.printStudent(students);
                    break;

                case 3:
                    System.out.print("Enter the ID : ");
                    long id = scanner.nextLong();
                    Student s = studentController.getStudentById(id);
                    if(s != null)
                        s.displayDetails();
                    else
                        System.out.println("Student not found");
                    break;

                case 4:
                    System.out.print("Enter the ID : ");
                    id = scanner.nextLong();
                    StudentDto studentDto = Students.readStudentDto(scanner);
                    studentController.modifyStudent(id, studentDto);
                    break;

                case 5:
                    System.out.print("Enter the ID : ");
                    id = scanner.nextLong();
                    studentController.removeStudent(id);
                    break;

                case 6:
                    flag = false;
                    break;

                default:
                    System.out.println("Invalid");
                    break;
            }
        }
    }
}
