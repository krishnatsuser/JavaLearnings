package org.example;

public class engine {
    String engineType;
    String enginePower;

    public engine(String engineType, String enginePower) {
        this.engineType = engineType;
        this.enginePower = enginePower;
    }

    public String getEngineType() {
        return engineType;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    public String getEnginePower() {
        return enginePower;
    }

    public void setEnginePower(String enginePower) {
        this.enginePower = enginePower;
    }

    public void display() {
        System.out.println("Engine Type: " + this.engineType + ", Engine Power: " + this.enginePower);
    }
}
