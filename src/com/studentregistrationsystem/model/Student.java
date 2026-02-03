package com.studentregistrationsystem.model;

public class Student {

    private int student_id;
    private String student_name;
    private int age;
    private double marks;
    private long mobile_number;
    private String stream;

    public String getStream() {
        return stream;
    }

    public void setStream(String stream) {
        this.stream = stream;
    }

    public long getMobile_number() {
        return mobile_number;
    }

    public void setMobile_number(long mobile_number) {
        this.mobile_number = mobile_number;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getStudent_name() {
        return student_name;
    }

    public void setStudent_name(String student_name) {
        this.student_name = student_name;
    }

    public int getStudent_id() {
        return student_id;
    }

    public void setStudent_id(int student_id) {
        this.student_id = student_id;
    }

    @Override
    public String toString() {
        return "Student Details " + "\n"+
                "------------------------------" + "\n"+
                "Student_ID     :" + student_id + "\n"+
                "Student_Name   :" + student_name + "\n"+
                "Age            :" + age + "\n"+
                "Marks          :" + marks + "\n"+
                "Mobile Number  :" + mobile_number + "\n"+
                "Stream         :" + stream + "\n" ;
    }
}
