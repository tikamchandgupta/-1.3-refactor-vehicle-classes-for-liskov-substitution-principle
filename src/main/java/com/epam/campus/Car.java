package com.epam.campus;

public class Car extends Vehicle{
    public Car(){
        this.wheels = 4;
        this.fuel = "diesel";
        this.airConditioning = false;
    }

    @Override
    public void startEngine(){
        System.out.println("Car's engine started");
    }
    @Override
    public void stopEngine(){
        System.out.println("Car's engine stopped");
    }
}
