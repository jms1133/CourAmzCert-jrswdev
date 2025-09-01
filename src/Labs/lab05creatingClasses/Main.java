package Labs.lab05creatingClasses;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Car myFirstCar = new Car();
        myFirstCar.make = "Toyota";
        myFirstCar.model = "Corolla";
        myFirstCar.color = "Black";
        myFirstCar.year = 2019;

        //Display the car details
        System.out.println("My first car:\n" + myFirstCar.getCarDetails());

        Car[] cars = new Car[5];

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i< cars.length; i++){
            cars[i] = new Car();

            System.out.println("Enter details for car " + (i+1) + ": ");

            System.out.print("Make: ");
            cars[i].make = scanner.nextLine();

            System.out.print("Model: ");
            cars[i].model = scanner.nextLine();

            System.out.print("Color: ");
            cars[i].color = scanner.nextLine();

            System.out.print("Year: ");
            cars[i].year = scanner.nextInt();
            scanner.nextLine();
        }

        System.out.println("Your Car Collection");
        for (int i = 0; i<cars.length;i++){
            String carDetails = cars[i].getCarDetails();
            System.out.println("*** Car " + (i+1) + " ***");
            System.out.println(carDetails);
        }
    }
}
