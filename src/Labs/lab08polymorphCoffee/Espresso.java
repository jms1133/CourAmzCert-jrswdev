package Labs.lab08polymorphCoffee;

public class Espresso extends Coffee{
    int numberOfShots;

    public Espresso(String name, String roast, double price, int numberOfShots) {
        super(name, roast, price);
        this.numberOfShots = numberOfShots;
    }

    public void printEspressoDetails() {
        System.out.printf(
                "You asked for %d servings! Every serving of Espresso costs $%.2f. Your total bill is $%.2f.\n",
                numberOfShots, price, numberOfShots * price);
    }
}
