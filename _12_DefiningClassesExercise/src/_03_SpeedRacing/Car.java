package _03_SpeedRacing;

public class Car {
    private String model;
    private double fuelAmount;
    private double fuelCostFor1Km;
    private int travelledDistance;

    public Car(String model, double fuelAmount, double fuelCostFor1Km) {
        this.model = model;
        this.fuelAmount = fuelAmount;
        this.fuelCostFor1Km = fuelCostFor1Km;
        this.travelledDistance = 0;
    }

    public boolean checkIfICanDrive(double distanceToDrive) {
        double neededFuel = distanceToDrive * this.fuelCostFor1Km;
        if (neededFuel <= this.fuelAmount) {
            this.travelledDistance += distanceToDrive;
            this.fuelAmount -= neededFuel;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("%s %.2f %d", this.model, this.fuelAmount, this.travelledDistance);
    }
}
