package com.student_management_system.model;

public class Student extends Person {

    private String grade;
    private String section;
    private double totalMarks;
    private String admissionDate;

    public Student() {}

    public Student(long id, String name, int age, String gender,
                   String contactNumber, String grade, String section,
                   double totalMarks, String admissionDate) {

        super(id, name, age, gender, contactNumber);
        this.grade = grade;
        this.section = section;
        this.totalMarks = totalMarks;
        this.admissionDate = admissionDate;
    }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }

    public double getTotalMarks() { return totalMarks; }
    public void setTotalMarks(double totalMarks) { this.totalMarks = totalMarks; }

    public String getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(String admissionDate) { this.admissionDate = admissionDate; }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Grade : " + grade);
        System.out.println("Section : " + section);
        System.out.println("Total Marks : " + totalMarks);
        System.out.println("Admission date : " + admissionDate);
    }

    @Override
    void work() {
        System.out.println("Studying");
    }
}
