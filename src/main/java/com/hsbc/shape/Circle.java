package com.hsbc.shape;

public class Circle implements Shape{

    double r;

    public Circle(double r) {
        this.r = r;
    }

    @Override
    public void calculateArea() {

        float pie=22/7;
        double areaofCircle=pie * r*r;
        System.out.println(areaofCircle);

    }
}
