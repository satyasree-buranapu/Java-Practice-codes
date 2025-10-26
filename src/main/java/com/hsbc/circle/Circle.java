package com.hsbc.circle;

import java.awt.geom.Area;

public class Circle {

    public void circle(){

        double area= 10;
        double radius=5;
        float pie=22/7;
        double r=2;
        double areaofCircle=pie * r*r;
         System.out.println("Area"+"="+ areaofCircle);
        //System.out.println("Area of circle for radius "+radius +" is "+areaofCircle);
    }

    public static void main(String[] args) {
        Circle circle=new Circle();
        circle.circle();
    }
}
//Area of circle for radius 5 is 100
