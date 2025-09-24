package DesignPatterns.BehavioralDesignPatterns;

abstract class Beverage {
    public void prepare() {
        boilWater();
        brew();
        pourInCup();
        addCondiments();
    }

    public void boilWater() {
        System.out.println("Boiling water...");
    }

    public void pourInCup() {
        System.out.println("Pouring into cup...");
    }

    abstract void brew();
    abstract void addCondiments();
}

class CoffeeBeverage extends Beverage {
    @Override
    public void brew() {
        System.out.println("Brewing coffee...");
    }

    public void addCondiments() {
        System.out.println("Adding sugar and milk...");
    }
}

class TeaBeverage extends Beverage {
    @Override
    public void brew() {
        System.out.println("Steeping tea bag...");
    }

    public void addCondiments() {
        System.out.println("Adding lemon...");
    }
}

public class TemplateDesignPattern {
    public static void main(String[] args) {
        CoffeeBeverage coffee = new CoffeeBeverage();
        coffee.boilWater();
        coffee.brew();
        coffee.addCondiments();
        coffee.pourInCup();

        TeaBeverage tea = new TeaBeverage();
        tea.boilWater();
        tea.brew();
        tea.addCondiments();
        tea.pourInCup();
    }
}
