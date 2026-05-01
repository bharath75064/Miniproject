package com.student_management_system.dto;

public class StudentDto {

    private int age;
    private String contactNumber;
    private String grade;
    private double totalMarks;

    public StudentDto() {}

    public StudentDto(int age, String contactNumber, String grade, double totalMarks) {
        this.age = age;
        this.contactNumber = contactNumber;
        this.grade = grade;
        this.totalMarks = totalMarks;
    }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public double getTotalMarks() { return totalMarks; }
    public void setTotalMarks(double totalMarks) { this.totalMarks = totalMarks; }
}