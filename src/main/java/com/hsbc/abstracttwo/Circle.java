package com.hsbc.abstracttwo;

public class Circle extends Shape {
    int radius;
    public Circle(int radius){
        this.radius=radius;
    }

    @Override
    public double calculateArea() {
       float pie =3.14f;
        double area_of_cirlce  = pie * this.radius *this.radius;
        return area_of_cirlce;
    }

    @Override
    public double calculatePerimeter() {
        float pie =3.14f;
        double perimeter_of_circle  = 2*pie*this.radius;
        return perimeter_of_circle;
    }
}
