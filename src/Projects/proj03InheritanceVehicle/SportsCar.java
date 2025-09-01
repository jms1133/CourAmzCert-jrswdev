package Projects.proj03InheritanceVehicle;

public class SportsCar extends Car {

    private int turboBoost;

    public SportsCar(String make, String model, String color){
        super(make, model, color);
        this.turboBoost = 0;
        System.out.println("SportsCar created.");
    }

    public void activateTurboBoost(){
        super.accelerate();
        this.turboBoost +=50;
        System.out.println("Turbo boost activated.");
    }
}
