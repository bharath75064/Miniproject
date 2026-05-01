package com.student_management_system.controller;

import com.student_management_system.dto.StudentDto;
import com.student_management_system.model.Student;
import com.student_management_system.repository.StudentRepoImplementation;
import com.student_management_system.repository.StudentRepository;

public class StudentController {

    private StudentRepository studentRepository = new StudentRepoImplementation();

    public void saveStudent(Student student) {
        if (student.getAge() < 0) {
            System.out.println("Age cannot be negative");
            return;
        }

        if (student.getName().isEmpty()) {
            System.out.println("Name cannot be empty");
            return;
        }

        studentRepository.createStudent(student);
    }

    public Student[] getAllStudent() {
        return studentRepository.getAllStudents();
    }

    public Student getStudentById(long id) {
        if (id < 0) {
            System.out.println("Id cannot be negative");
            return null;
        }
        return studentRepository.getStudentById(id);
    }

    public void modifyStudent(long id, StudentDto studentDto) {
        if (id < 0) {
            System.out.println("Id cannot be negative");
            return;
        }
        studentRepository.updateStudent(id, studentDto);
    }

    public void removeStudent(long id) {
        if (id < 0) {
            System.out.println("Id cannot be negative");
            return;
        }
        studentRepository.deleteStudent(id);
    }
}
