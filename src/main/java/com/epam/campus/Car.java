package com.epam.campus;

public class Car extends Vehicle{
    public Car(){
        this.wheels = 4;
        this.fuel = "diesel";
        this.AirConditioning = false;
    }
    @Override
    public void drive(){
        System.out.println("Car has started");
    }
}
