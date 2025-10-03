package com.hsbc.abstracttwo;

public class Rectangle extends Shape {
    int length;
    int width;
    public Rectangle(int length, int width){
        this.length=length;
        this.width=width;

    }

    @Override
    public double calculateArea() {
        double Area=length*width;
        return Area;
    }

    @Override
    public double calculatePerimeter() {
        double calculatePerimeter=2*(length+width);
        return calculatePerimeter;
    }
}
