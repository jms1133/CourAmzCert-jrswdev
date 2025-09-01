package Projects.proj06Zoo;

public class Penguin extends Animal implements Walk, Swim{
    private boolean isSwimming;
    private int walkingSpeed, swimmingSpeed;

    public Penguin(){
        super("Penguin");
    }

    public boolean isSwimming() {
        return isSwimming;
    }

    public int getWalkingSpeed() {
        return walkingSpeed;
    }

    public int getSwimmingSpeed() {
        return swimmingSpeed;
    }

    public void setIsSwimming(boolean isSwimming) {
        this.isSwimming = isSwimming;
    }

    public void setWalkingSpeed(int walkingSpeed) {
        this.walkingSpeed = walkingSpeed;
    }

    public void setSwimmingSpeed(int swimmingSpeed) {
        this.swimmingSpeed = swimmingSpeed;
    }

    @Override
    public void eatingFood(){
        System.out.println(getNameOfAnimal() + ": I am eating delicious fish.");
    }

    public void eatingCompleted(){
        System.out.println(getNameOfAnimal() + ": I have eaten delicious fish!");
    }


    @Override
    public void swimming() {
        System.out.println(getNameOfAnimal() + ": I am swimming at the speed of " + getSwimmingSpeed() +
                " nautical miles per hour.");
    }

    @Override
    public void walking() {
        System.out.println(getNameOfAnimal() + ": I am walking at the speed " + getWalkingSpeed() + " mph.");
    }
}
