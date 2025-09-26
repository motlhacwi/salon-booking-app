/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.tut;

import java.util.ArrayList;

/**
 *
 * @author DELL
 */
public class StudentManager implements CommonOperations{

    private ArrayList<Student> students;

    public StudentManager() {
       students = new ArrayList<>();
    }
    
    @Override
    public boolean add(Object t) {
       students.add((Student) t);
       return true;
    }

    @Override
    public Object get(Object t) {
       if(students.contains(t)){
           return students.get(students.indexOf(t));
       }else{
           return null;
       }
    }

    @Override
    public ArrayList getAll() {
      if(students.isEmpty()){
          return null;
      }else{
          return students;
      }
    }

    @Override
    public boolean delete(Object t) {
       if(students.remove(t)){
           return true;
       }else{
           return false;
       }
    }

    @Override
    public boolean Update(Object t) {
      if(students.contains(t)){
          int index = students.indexOf(t);
          students.set(index , (Student) t);
          return true;
      } else{
          return false;
      }
    }
    
}
