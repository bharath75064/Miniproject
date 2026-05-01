package com.student_management_system.repository;

import com.student_management_system.dto.StudentDto;
import com.student_management_system.model.Student;

public class StudentRepoImplementation implements StudentRepository {

    private Student[] students = new Student[100];
    private int index;

    @Override
    public void createStudent(Student student) {
        if(index < students.length) {
            students[index++] = student;
            System.out.println("Student added Successfully");
            return;
        }

        for(int i = 0; i < students.length; i++) {
            if(students[i] == null) {
                students[i] = student;
                System.out.println("Student added Successfully");
                return;
            }
        }
    }

    @Override
    public Student[] getAllStudents() {
        return students;
    }

    @Override
    public Student getStudentById(long id) {
        for(Student student : students) {
            if(student != null && id == student.getId()) {
                return student;
            }
        }
        return null;
    }

    @Override
    public void updateStudent(long id, StudentDto studentDto) {
        Student student = getStudentById(id);

        if(student != null) {
            student.setAge(studentDto.getAge());
            student.setContactNumber(studentDto.getContactNumber());
            student.setGrade(studentDto.getGrade());
            student.setTotalMarks(studentDto.getTotalMarks());
            System.out.println("Student updated successfully");
        } else {
            System.out.println("Student not found");
        }
    }

    @Override
    public void deleteStudent(long id) {
        for(int i = 0; i < students.length; i++) {
            if(students[i] != null && id == students[i].getId()) {
                students[i] = null;
                System.out.println("Student deleted Successfully");
                return;
            }
        }
        System.out.println("Student not found");
    }
}
