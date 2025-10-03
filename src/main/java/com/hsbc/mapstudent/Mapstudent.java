package com.hsbc.mapstudent;

import java.util.HashMap;
import java.util.Map;

public class Mapstudent {
    Map<String, Integer> map1=new HashMap<>();
    public void new_student(String name,int marks){
        map1.put(name,marks);
    }
    public void update_marks(String name,int marks){
        if(map1.containsKey(name)){
            map1.put(name,marks);

        }
    }
    public void remove_student(String name){
        map1.remove(name);
    }
    public void  print_all_students_and_their_marks(){
        map1.forEach((s, integer) -> System.out.println(s+integer));
    }

    public static void main(String[] args) {
        Mapstudent mapstudent=new Mapstudent();
        mapstudent.new_student("Satya",500);
        mapstudent.update_marks("shubham",400);
       // mapstudent.remove_student("shubham");
        mapstudent.print_all_students_and_their_marks();
    }

}
