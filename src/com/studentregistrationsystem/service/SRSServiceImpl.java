package com.studentregistrationsystem.service;

import com.studentregistrationsystem.model.Student;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class SRSServiceImpl implements SRSservice{
    Scanner sc = new Scanner(System.in);
    Map<Integer , Student> studentMap = new LinkedHashMap<Integer , Student>();
    @Override
    public void registerStudent() {
        System.out.println("How many students do you want to register?");
        int n = sc.nextInt();
        for (int i=1; i<=n; i++){
            Student student = new Student();
            System.out.println("Enter Student ID : ");
            student.setStudent_id(sc.nextInt());
            System.out.println("Enter Student Name : ");
            student.setStudent_name(sc.next());
            System.out.println("Enter Student Age : ");
            student.setAge(sc.nextInt());
            System.out.println("Enter Student Marks : ");
            student.setMarks(sc.nextDouble());
            System.out.println("Enter Student Mobile Number : ");
            student.setMobile_number(sc.nextLong());
            System.out.println("Enter Student Stream : ");
            student.setStream(sc.next());
            studentMap.put(student.getStudent_id(), student);
            System.out.println("Student " + student.getStudent_name() + " Registered Successfully.....!");
        }
    }

    @Override
    public void displayAllStudents() {

//        System.out.println("Student Details " + "\n");
        Set<Integer> sidKeys = studentMap.keySet();
        for (Integer sid : sidKeys){
            System.out.println(studentMap.get(sid));
        }
    }

    @Override
    public void displayStudentById() {
        System.out.println("Enter Student ID : ");
        int sid = sc.nextInt();
        boolean flag = false;
        Set<Integer> sidKeys = studentMap.keySet();
        for (Integer sidkey : sidKeys ){
            if (sidkey == sid){
                flag = true;
                System.out.println(studentMap.get(sid));
            }
        }
        if(!flag){
            System.out.println("Student ID Not Found");
        }
    }

    @Override
    public void deleteStudentById() {
        System.out.println("Enter Student ID : ");
        int sid = sc.nextInt();
        if (studentMap.remove(sid) != null){
            System.out.println("Student Deleted Successfully.....!");
        }else {
            System.out.println("Student ID Not Found");
        }
    }

    @Override
    public void updateStudentDetails() {

    }

    @Override
    public void displayStudentDetailsBasedOnStream() {
        System.out.println("Enter Student ID : ");
        int sid = sc.nextInt();
        Student student = studentMap.get(sid);
        if (student == null){
            System.out.println("Student Not Found");
            return;
        }

        System.out.println("Enter New Student ID : ");
        student.setStudent_id(sc.nextInt());
        System.out.println("Enter New Student Name : ");
        student.setStudent_name(sc.next());
        System.out.println("Enter New Student Age : ");
        student.setAge(sc.nextInt());
        System.out.println("Enter New Student Marks : ");
        student.setMarks(sc.nextDouble());
        System.out.println("Enter New Student Mobile Number : ");
        student.setMobile_number(sc.nextLong());
        System.out.println("Enter New Student Stream : ");
        student.setStream(sc.next());
        System.out.println("Student Details Updated Successfully.....!");

    }

    @Override
    public void displayStudentCount() {
        System.out.println("The Student Count is : " + studentMap.size());
    }
}
