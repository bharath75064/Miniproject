package com.student_management_system.repository;

import com.student_management_system.dto.StudentDto;
import com.student_management_system.model.Student;

public interface StudentRepository {

    void createStudent(Student student);
    Student[] getAllStudents();
    Student getStudentById(long id);
    void updateStudent(long id, StudentDto studentDto);
    void deleteStudent(long id);
}
