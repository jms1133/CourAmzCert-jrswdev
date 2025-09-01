package Projects.proj06Zoo;

public class Dolphin extends Animal implements Swim {
    private String color;
    private  int swimmingSpeed;

    public Dolphin() {
        super("Dolphin");
    }

    public String getColor() {
        return color;
    }

    public int getSwimmingSpeed() {
        return swimmingSpeed;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setSwimmingSpeed(int swimmingSpeed) {
        this.swimmingSpeed = swimmingSpeed;
    }

    public void eatingFood(){
        System.out.println("Dolphin: I am eating delicious fish.");
    }
    @Override
    public void eatingCompleted() {
        System.out.println("Dolphin: I have eaten fish.");
    }

    @Override
    public void swimming() {
        System.out.println("Dolphin: I am swimming at the speed of " + getSwimmingSpeed() +
                " nautical miles per hour.");
    }

    @Override
    public String toString() {
        return "Dolphin{" +
                "color='" + color + '\'' +
                ", swimmingSpeed=" + swimmingSpeed +
                '}';
    }
}
