package com.hsbc.vechile;

public class Run {
    public static void main(String[] args) {
        Car car=new Car();
        Bike bike=new Bike();
        Run run=new Run();
        run.Vechile(bike);

    }
    public void Vechile(Vechile vechile){
        vechile.startEngine();

    }
}
