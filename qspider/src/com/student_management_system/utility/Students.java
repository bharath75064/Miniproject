package com.student_management_system.utility;

import java.util.Scanner;
import com.student_management_system.dto.StudentDto;
import com.student_management_system.model.Student;

public class Students {

    public static Student readStudent(Scanner scanner) {
        Student student = new Student();

        System.out.print("Enter the ID : ");
        student.setId(scanner.nextLong());

        System.out.print("Enter the name : ");
        scanner.nextLine();
        student.setName(scanner.nextLine());

        System.out.print("Enter the age : ");
        student.setAge(scanner.nextInt());

        System.out.print("Enter the gender : ");
        student.setGender(scanner.next());

        System.out.print("Enter the contact number : ");
        student.setContactNumber(scanner.next());

        System.out.print("Enter the grade : ");
        student.setGrade(scanner.next());

        System.out.print("Enter the total marks : ");
        student.setTotalMarks(scanner.nextDouble());

        System.out.print("Enter the section : ");
        student.setSection(scanner.next());

        System.out.print("Enter the admission date : ");
        student.setAdmissionDate(scanner.next());

        return student;
    }

    public static void printStudent(Student[] students) {
        for(Student student : students) {
            if(student != null)
                student.displayDetails();
        }
    }

    public static StudentDto readStudentDto(Scanner scanner) {
        StudentDto studentDto = new StudentDto();

        System.out.print("Enter the age : ");
        studentDto.setAge(scanner.nextInt());

        System.out.print("Enter the contact number : ");
        studentDto.setContactNumber(scanner.next());

        System.out.print("Enter the total marks : ");
        studentDto.setTotalMarks(scanner.nextDouble());

        System.out.print("Enter the grade : ");
        studentDto.setGrade(scanner.next());

        return studentDto;
    }
}
