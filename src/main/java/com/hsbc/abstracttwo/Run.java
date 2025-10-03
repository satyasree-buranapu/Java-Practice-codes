package com.hsbc.abstracttwo;

import java.lang.reflect.Parameter;

public class Run {
    public static void main(String[] args) {
        Circle circle=new Circle(27);
        circle.calculateArea();
        double area=circle.calculateArea();
        System.out.println(area);
        double perimeter=circle.calculatePerimeter();
        System.out.println(perimeter);


        Rectangle rectangle=new Rectangle(25,6);
        rectangle.calculatePerimeter();
        double areaofrectangle= rectangle.calculateArea();
        System.out.println(areaofrectangle);
        double perimeterofrectangle=rectangle.calculatePerimeter();
        System.out.println(perimeterofrectangle);

    }
}
