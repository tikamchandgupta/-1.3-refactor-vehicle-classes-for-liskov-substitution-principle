package com.epam.campus;

public class ElectricCar extends Vehicle{
    public ElectricCar(){
        this.wheels = 4;
        this.fuel = "Electircity";
        this.AirConditioning = true;
    }
    @Override
    public void drive(){
        System.out.println("Electirc car has started");
    }
}
