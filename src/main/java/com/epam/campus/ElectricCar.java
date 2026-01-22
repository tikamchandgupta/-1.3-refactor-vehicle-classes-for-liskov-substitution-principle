package com.epam.campus;

public class ElectricCar extends Vehicle{
    public ElectricCar(){
        this.wheels = 4;
        this.fuel = "Electircity";
        this.airConditioning = true;
    }
    @Override
    public void startEngine(){
        System.out.println("ElectircCar's engine started");
    }
    @Override
    public void stopEngine(){
        System.out.println("ElectricCar's engine stopped");
    }
}
