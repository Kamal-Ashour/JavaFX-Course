package Lecture_12.model;

import java.time.LocalDate;

public class Student {

    private String studentId;
    private String studentName;
    private String gender;
    private String major;
    private String level;
    private double GPA;
    private LocalDate birthDate;
    private String imagePath;
    private String notes;


    public Student(String studentId, String studentName, String gender, String major, String level, double GPA, LocalDate birthDate, String imagePath, String notes) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.gender = gender;
        this.major = major;
        this.level = level;
        this.GPA = GPA;
        this.birthDate = birthDate;
        this.imagePath = imagePath;
        this.notes = notes;
    }

    public Student() {
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }


    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }


    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }


    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }


    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }


    public double getGPA() {
        return GPA;
    }

    public void setGPA(double GPA) {
        this.GPA = GPA;
    }


    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }


    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }


    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

}
