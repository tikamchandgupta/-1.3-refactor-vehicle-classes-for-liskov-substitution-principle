package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle electriCar = new ElectricCar();
        car.startEngine();
        car.stopEngine();
        electriCar.startEngine();
        electriCar.stopEngine();
    }
}
