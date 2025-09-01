/** TODO 1: Import the Scanner **/
import java.util.Scanner;

// Beginning of the main class. The name of the main class and the file should be same.
public class Main {

    // Beginning of main method - a program starts from this method and ends here
    public static void main(String []args) {

        /** TODO 2: Create a Scanner variable named "keyboard" **/
        Scanner keyboard = new Scanner(System.in);
        int subChoice;

        /** TODO 3: A variable for getting the day of the week is given below **/
        /**         Initialize the variable to have the value 1 **/
        /** 1- is Monday, 2- is Tuesday and so on **/
        int dayOfTheWeek = 1;

        /** TODO 4: Display a menu to get the day of the week from the user **/

        System.out.println("********** MENU *****************");
        System.out.println("These are the choices for week of the day. \n Please enter only values from 1-7:");
        System.out.println("1. MONDAY\n2. TUESDAY\n3. WEDNESDAY\n4. THURSDAY\n5. FRIDAY\n6. SATURDAY\n7. SUNDAY\n***********************************");


        /** TODO 5: Prompt Toni for input. Also let Toni know the valid choices like (1-7). **/
        System.out.println();
        dayOfTheWeek = keyboard.nextInt();

        /** TODO 6: Create a switch with case values from 1-7 to handle the schedule **/
        /**         for the input in "dayOfTheWeek" **/
        switch (dayOfTheWeek) {
            case 1:
                System.out.println("Monday: It is back to work... Did you have your breakfast?\n*********** SUB MENU FOR MONDAY ******\n" +
                        "1. Yes, I had my breakfast\n" +
                        "2. No, I would like one\n" +
                        "**************************************");
                subChoice = keyboard.nextInt();
                if (subChoice==1){
                    System.out.println("Good. Now you have a catchup meeting at 9AM Prepare your notes.");
                } else if (subChoice==2) {
                    System.out.println("Lets us divert on Highway 54 and have a Burger on the drive in.");
                } else {
                    System.out.println("Your answer was " + subChoice + ". NO such choice available.");
                }
                break;
            case 2:
                System.out.println("Tuesday: It is back to code. What language will you be using today?\n*********** SUB MENU FOR TUESDAY ******\n" +
                        "1. C++\n" +
                        "2. Java\n" +
                        "**************************************");
                subChoice = keyboard.nextInt();
                if (subChoice==1){
                    System.out.println("Nice!. Use C++ when you want things to run fast.");
                } else if (subChoice==2) {
                    System.out.println("Great! Just as a Soft Dev should do it.");
                } else {
                    System.out.println("Your answer was " + subChoice + ". That might not be a great language for coding =).");
                }
                break;
            case 3:
                System.out.println("Wednesday! What kind of Design are you using?\n*********** SUB MENU FOR WEDNESDAY ******\n" +
                        "\n (1) Simple Design \n(2) Complex Design" +
                        "**************************************");
                subChoice = keyboard.nextInt();
                if (subChoice==1){
                    System.out.println("Simple Design... Nice!");
                } else if (subChoice==2) {
                    System.out.println("Complex Design, great!");
                } else {
                    System.out.println("Your answer was " + subChoice + ". That might not be a great design choice.");
                }
                break;
            case 4:
                System.out.println("Thursday: Time to get coding! What IDE will you be using?\n*********** SUB MENU FOR THURSDAY ******\n" +
                        "1. VSCode\n" +
                        "2. IntelliJ\n" +
                        "3. Eclipse\n" +
                        "**************************************");
                subChoice = keyboard.nextInt();
                switch (subChoice) {
                    case 1:
                        System.out.println("VSCode, a great choice!");
                        break;
                    case 2:
                        System.out.println("IntelliJ, a great choice!");
                        break;
                    case 3:
                        System.out.println("Eclipse, a great choice!");
                        break;
                    default:
                        System.out.println("No such option available. Are you sure that is a good IDE?");
                }
                break;
            case 5:
                System.out.println("Finally Friday! Did you have any errors on your tests? (1) Yes (0) No");
                subChoice = keyboard.nextInt();
                System.out.println(subChoice + ": errors are part of the process ;)");

                System.out.println("Where are we going to chill out today?\n" +
                        "*********** SUB MENU FOR FRIDAY ******\n" +
                        "(1) At home \n(2) In a bar \n(3) with friends \n(4) at a nightclub\n" +
                        "**************************************");
                subChoice = keyboard.nextInt();
                switch (subChoice) {
                    case 1:
                        System.out.println("A movie or videogame sounds fun!");
                        break;
                    case 2:
                        System.out.println("Let's go get a pint!");
                        break;
                    case 3:
                        System.out.println("Maybe to play some MTG!");
                        break;
                    case 4:
                        System.out.println("Let's dance baby!");
                    default:
                        System.out.println("No such option available. Are you sure that is a good plan?");
                }

                break;
            case 6:
                System.out.println("Saturday. Nice day to chill.");
                break;
            case 7:
                System.out.println("Sunday, family day.");
                break;
            default:
                System.out.println("Wrong input. Please enter only values from 1-7.");

                /** TODO 6(a): Implement all other cases for Tuesday to Sunday **/

                /** TODO 6(b): Implement "default" to handle Toni entering  **/
                /**            values less than 1 or more than 7 **/
        }

        /** TODO 7: Introduce a "break" after each case code, except the last  **/

        /** TODO 8: Go below the TODO 2 after the creation of Scanner variable  **/
        /**         and declare a variable "subChoice" **/

        /** TODO 9: Move below the display "Monday: It is back to work....." **/
        /**         in case 1 and create a menu  **/
        /** The sub-menu inside case 1 show appear as below:

         *********** SUB MENU FOR MONDAY ******
         * 1. Yes, I had my breakfast
         2. No, I would like one
         **************************************

         **/

        /** TODO 10: After the sub-menu inside case 1, prompt for input on choice **/
        /**         from Toni and store it in the variable subChoice **/

        /** TODO 11: Display appropriate response to Toni, based on value in **/
        /**          variable subChoice using if, if-else, else **/
        /**
         1. When subChoice has value of 1 display -
         Good. Now you have a catchup meeting at 9AM Prepare your notes

         2. When subChoice has value of 2 display -
         Lets us divert on Highway 54 and have a Burger on the drive in

         3. When subChoice has any other value then 1 or 2 display -
         NO such choice available
         **/


    } //end of main method

} //end of the main class