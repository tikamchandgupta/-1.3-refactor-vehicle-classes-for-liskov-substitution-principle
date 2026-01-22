package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        Vehicle car = new Car();
        Vehicle electriCar = new ElectricCar();
        car.drive();
        electriCar.drive();
    }
}
