package Labs.lab05creatingClasses;

public class Car {
    String make, model, color;
    int year;

    public String getCarDetails() {
        return "Make: " + make + "\nModel: " + model +
                "\nColor: " + color + "\nYear: " + year;
    }
}
