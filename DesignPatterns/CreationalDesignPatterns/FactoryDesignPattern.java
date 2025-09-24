package DesignPatterns.CreationalDesignPatterns;

interface Vehicle {
    public void run();
}

class Car implements Vehicle {
    @Override
    public void run() {
        System.out.println("Car is running...");
    }
}

class Bicycle implements Vehicle {
    @Override
    public void run() {
        System.out.println("Bicycle is running...");
    }
}

class Motorcycle implements Vehicle {
    @Override
    public void run() {
        System.out.println("Motorcycle is running...");
    }
}

class VehicleFactory {
    public static Vehicle getVehicle(String vehicle) {
        if (vehicle.equals("Car")) {
            return new Car();
        } else if (vehicle.equals("Bicycle")) {
            return new Bicycle();
        } 
        return new Motorcycle();
    }
}

public class FactoryDesignPattern {
    public static void main(String[] args) {
        Vehicle car = VehicleFactory.getVehicle("Car");
        car.run();
    }
}
