package com.studentregistrationsystem.controller;

import com.studentregistrationsystem.service.SRSServiceImpl;
import com.studentregistrationsystem.service.SRSservice;

import java.util.Scanner;

public class SRSController {
    public static void main(String[] args) {

        System.out.println("\n");
        System.out.println("------------------------WELCOME TO STUDENT REGISTRATION SYSTEM----------------------");
        Scanner sc = new Scanner(System.in);
        SRSservice student = new SRSServiceImpl();

        boolean flag = true;
        while(flag){

            System.out.println("1.Register Student");
            System.out.println("2.Display All Students");
            System.out.println("3.Display Student By ID");
            System.out.println("4.Delete Student By ID");
            System.out.println("5.Update Student Details");
            System.out.println("6.Display Student Details Based On Stream");
            System.out.println("7.Display Student Count");
            System.out.println("8.Exit");
            System.out.println("\n");



            System.out.println("Enter Your Choice : ");
            int choice = sc.nextInt();
            switch (choice){
                case 1:
                    student.registerStudent();
                    break;
                case 2:
                    student.displayAllStudents();
                    break;
                case 3:
                    student.displayStudentById();
                    break;
                case 4:
                    student.deleteStudentById();
                    break;
                case 5:
                    student.updateStudentDetails();
                    break;
                case 6:
                    student.displayStudentDetailsBasedOnStream();
                    break;
                case 7:
                    student.displayStudentCount();
                case 8:
                    flag = false;
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
