package Projects.proj04onlineShoppingPlatform;

public class Electronics extends Product {
    int warrantyPeriodInMonths;

    public Electronics(String name, double price, int warrantyPeriodInMonths) {
        super(name, price);
        this.warrantyPeriodInMonths = warrantyPeriodInMonths;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("Warranty: %d months.\n", warrantyPeriodInMonths);
    }
}
