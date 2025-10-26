//package com.hsbc.odd;
//
//public class Odd {
//    public void odd() {
//        int num=8;
//        if (num % 2 == 0) {
//            System.out.println(num + "Even");
//        } else {
//            System.out.println(num + "Odd");
//        }
//
//            }
//        }

package com.hsbc.odd;

public class Odd {
    public void odd() {
        int num=8;
        if (num % 2 == 0) {
            System.out.println(num + "Even");
            System.out.println("for the given number "+num +" it is even");
        } else {
            System.out.println(num + "Odd");
            System.out.println("for the given number "+num +"it is odd");
        }

    }

    public static void main(String[] args) {
        Odd odd=new Odd();
        odd.odd();
    }
}