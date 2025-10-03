package com.hsbc.shape;

public class Rectangle implements Shape {
    double length;
    double breadth;

    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    public void calculateArea() {
        double area=length*breadth;
        System.out.println(area);

    }
}
