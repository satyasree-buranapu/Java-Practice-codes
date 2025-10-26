package com.interviewpractice.arrayexamples;

public class Arraysearchelement {

    public void arraysearch() {
        String[] a = new String[5];

        a[0] = "Hi";
        a[1] = "Hello";
        a[2] = "How";
        a[3] = "Are";
        a[4] = "You";

        boolean search = false;
        for (int i = 0; i < a.length; i++) {
            if (a[i].equals("Are")) {
                search = true;
            }
        }
        if (search) {
            System.out.println("Element found");
        } else {
            System.out.println("Element not found");
        }
    }



    public static void main(String[] args) {
        Arraysearchelement arraysearchelement=new Arraysearchelement();
        arraysearchelement.arraysearch();
    }
}
