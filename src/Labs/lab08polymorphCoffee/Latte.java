package Labs.lab08polymorphCoffee;

public class Latte extends Coffee{
    String milkType, syrupFlavor;
    public Latte(String name, String roast, double price,
                 String milkType, String syrupFlavor) {
        super(name, roast, price);
        this.milkType = milkType;
        this.syrupFlavor = syrupFlavor;
    }

    public void printLatteDetails() {
        System.out.printf(
                    "Your latte has %s milk and %s flavor.\n" +
                    "Your total bill is $%.2f.\n",
                    milkType, syrupFlavor, price
        );
    }
}
