package Labs.lab03driveSimulator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // TODO 1: Declare the necessary variables for the car's state and add scanner object
        boolean isEngineOn = false;
        String gear = "P"; //P, D or R
        int speed = 0;
        int topSpeed = 200;
        int choice = 0;
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Welcome to the drive Simulator!");
        while (choice != 5){
            // TODO 2: Display the current state of the car (engine state, gear, speed)
            System.out.println("------ Car Dashboard ------");
            System.out.println("Is the engine on? " + isEngineOn);
            System.out.println("Gear: " + gear);
            System.out.println("Speed: " + speed);
            System.out.println("------ End of Car Dashboard ------");

            // TODO 3: Add print statements for each variable you want to display or options available to the user
            System.out.println("Menu:");
            System.out.println("1. Turn the engine on/off ");
            System.out.println("2. Change gear (P, D, R)");
            System.out.println("3. Accelerate");
            System.out.println("4. Break");
            System.out.println("5. Exit");

            // TODO 4: Prompt the user for their choice and store it in the 'choice' variable
            System.out.print("Enter your choice: ");
            choice = keyboard.nextInt();
            System.out.println("Choice: " + choice);

            // TODO 5: Implement a switch statement to handle the different menu choices
            switch (choice) {
                case 1:
                    isEngineOn = !isEngineOn;
                    break;
                case 2:
                    System.out.println("Enter gear (P, D, R): ");
                    gear = keyboard.next().toUpperCase();
                    break;
                case 3:
                    if (!isEngineOn || gear.equals("P")) {
                        System.out.println("Cannot accelerate while engine is off or while gear is 'P'.");
                    } else if (speed >= topSpeed) {
                        System.out.println("Max Speed! Cannot go faster");
                    } else {
                        speed += 10;
                    }
                    break;
                case 4:
                    if (isEngineOn && speed > 0) {
                        if (speed >= 10) {
                            speed -= 10;
                        } else {
                            speed = 0;
                        }
                    } else {
                        System.out.println("No need to break. The car is already stopped ;)");
                    }
                    break;
                case 5:
                    System.out.println("Driving simulator off. Bye!");
                    break;
                default:
                    System.out.println("Please select a valid option.");
            }
        }

        // TODO 6: Make sure the program runs until the user decides it's time to stop. Consider enclosing TODO 2 -> TODO 5 above in a while loop!


    }
}
