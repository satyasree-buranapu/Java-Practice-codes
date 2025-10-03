package com.hsbc.person;

public class Person {


    public void person(String name, int age, int height){

        System.out.println(name);
        System.out.println(age);
        System.out.println(height);
        //System.out.println("Total fare of the distance for " +distance +" KM is " +totalfare +" RS");
        //System.out.println("Person information { name="+name+" , age="+age+" , height="+height +")" );
        String info = "Person information { name="+name+" , age="+age+" , height="+height +")";
        int len= info.length();
        System.out.println(len);
        String str=info.substring(26,31);
        System.out.println(str);
        char a= info.charAt(10);
        System.out.println(a);
    }
    
}
//Person Information { name = Satya , age = 25 , height = 5)

