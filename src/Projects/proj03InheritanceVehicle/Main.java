package Projects.proj03InheritanceVehicle;

import Labs.lab02buildingASchedule.Solution;

public class Main {

    public static void main(String[] args) {
        SportsCar ferrari = new SportsCar("Ferrari", "F8 Tributo", "Yellow");

        ferrari.activateTurboBoost();

        System.out.println(ferrari.model + " is running at " + ferrari.getSpeed() + " miles per hour.");
    }

}
