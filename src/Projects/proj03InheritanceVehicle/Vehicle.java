package Projects.proj03InheritanceVehicle;

public class Vehicle {
    String make, model, color;
    int speed;

    public Vehicle(String make, String model, String color) {
        this.make = make;
        this.model = model;
        this.color = color;
        this.speed = 0;
    }

    protected void accelerate() {
        this.speed += 5;
    }

    public int getSpeed() {
        return speed;
    }
}
