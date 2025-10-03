package com.hsbc.abstractanimal;

public class Run {
    public static void main(String[] args) {
        Animal animal=new Tiger();
        animal.makeSound();
        String str=animal.getJungle();
        System.out.println(str);

        Animal animal1=new Bird();
        animal1.makeSound();
      String str1=animal1.getJungle();
        System.out.println(str1);
    }
}
