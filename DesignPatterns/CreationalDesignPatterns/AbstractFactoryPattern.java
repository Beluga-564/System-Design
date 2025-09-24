package DesignPatterns.CreationalDesignPatterns;

interface  Vehicle {
    void start();
    void stop();
}

class Honda implements Vehicle {
    @Override
    public void start() {
        System.out.println("Honda car is starting");
    }

    public void stop() {
        System.out.println("Honda car is stopping");
    }
}

class Toyota implements Vehicle {
    @Override
    public void start() {
        System.out.println("Toyota car is starting");
    }

    public void stop() {
        System.out.println("Toyota car is stopping");
    }
}

class BMW implements Vehicle {
    @Override
    public void start() {
        System.out.println("BMW car is starting");
    }

    public void stop() {
        System.out.println("BMW car is stopping");
    }
}

interface VehicleFactory {
    Vehicle createVehicle();
}

class HondaFactory implements VehicleFactory {
    @Override
    public Vehicle createVehicle() {
        return new Honda();
    }
}

class ToyotaFactory implements VehicleFactory {
    @Override
    public Vehicle createVehicle() {
        return new Toyota();
    }
}

class BMWFactory implements VehicleFactory {
    @Override
    public Vehicle createVehicle() {
        return new BMW();
    }
}

public class AbstractFactoryPattern {
    public static void main(String[] args) {
        VehicleFactory factory = new HondaFactory();
        Vehicle vehicle = factory.createVehicle();
        vehicle.start();
        vehicle.stop();
    }
}
