package OOPS;

interface Vehicle {
    public void start();
}

class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Starting the Car");
    }
}

class Bike implements Vehicle {
    @Override
    public void start() {
        System.out.println("Starting the Bike");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Vehicle car = new Car();
        car.start();
    }
}
