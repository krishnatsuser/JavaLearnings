package org.example;

public class car {
    String model;
    String color;

    public car(String model, String color) {
        this.model = model;
        this.color = color;
    }

    private engine engine;

    public engine getEngine() {
        return engine;
    }

    public void setEngine(engine engine) {
        this.engine = engine;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void printCar(){
        System.out.println("Model: " + this.model+", Color: " + this.color+", EngineType: " + engine.engineType + ", EnginePower: " + engine.enginePower);
    }
}
