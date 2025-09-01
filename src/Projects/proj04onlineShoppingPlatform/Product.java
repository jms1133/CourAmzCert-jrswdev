package Projects.proj04onlineShoppingPlatform;

public class Product {
    String name;
    double price;

    public Product(String name, double price){
        this.name = name;
        this.price = price;
    }

    public void  displayInfo(){
        System.out.printf("Product %s,  Price: $%.2f\n", name, price);
    }
}
