package org.example;

public class Main {
    public static void main(String[] args) {
        car c1 = new car("Hyundai", "White");
        engine E = new engine("Petrol", "1500");
        c1.setEngine(E);
        c1.printCar();
    }
}
