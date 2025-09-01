package Projects.proj04onlineShoppingPlatform;

public class Clothing extends Product {
    String size;

    public Clothing(String name, double price, String size) {
        super(name, price);
        this.size = size;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("The size of the clothing is %s.", size);
    }
}
