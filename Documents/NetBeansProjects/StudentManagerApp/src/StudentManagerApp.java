
package studentmanagerapp;

import java.util.ArrayList;
import java.util.Scanner;
import za.ac.tut.Student;
import za.ac.tut.StudentManager;

public class StudentManagerApp {

    public static void main(String[] args) {
       int option;
       Student student;
       StudentManager sm = new StudentManager();
       option=displayOptions();
       while(option !=5){
           switch(option){
               case 1: student=createStudent();
                        if(sm.add(student)){
                            System.out.println("the student has been added");
                        }else{
                            System.out.println("the student was not added");
                        }
                break;
               case 2:  student=createStudent();
                        if(sm.get(student)==null){
                            System.out.println("the student was not found");
                        }else{
                            System.out.println("the student was found");
                        }
                break;
               case 3:  ArrayList<Student> students = sm.getAll();
                        if(students==null){
                            System.out.println("the list is empty");
                        }else{
                            displayStudent(students);
                        }
                break;
               case 4:  student=createStudent();
                        if(sm.delete(student)){
                            System.out.println("the student has been deleted");
                        }else{
                            System.out.println("the student was not deleted");
                        }
                break;
               case 5: student=createStudent();
                        if(sm.Update(student)){
                            System.out.println("the student has been updated");
                        }else{
                            System.out.println("the student was not updated");
                        }
               default :System.out.println("invalid option");
            }                 

           }
           option = displayOptions();
       }
        
    }

    private static int displayOptions() {
       int option;
       Scanner input = new Scanner(System.in);
       System.out.println("********OPTIONS*********");
       System.out.println("1.add student\n2.get student\n3.dsplay all students\n4.delete student\n5.update student");
       option=input.nextInt();
       return option;
    }

    private static Student createStudent() {
      String name;
      int age;
      Student student;
      Scanner input= new Scanner(System.in);
      System.out.println("Enter your name :");
      name = input.next();
      System.out.println("Enter your age :");
      age = input.nextInt();
      student = new Student(name,age);
      return student;
      
    }

    private static void displayStudent(ArrayList<Student> students) {
        String name,data="";
        int age;
        System.out.println("list of students");
        System.out.println("________________");
        for(Student student:students){
        name = student.getName();
        age= student.getAge();
        data = data+"name :"+name+"\nage :"+age;

        }
        System.out.println(data);
    }

    

