package Projects.proj06Zoo;

public class Tiger extends Animal implements Walk{
    private int numberOfStripes;
    private int  speed;
    private String soundLevelOfRoar;

    public Tiger() {
        super("Tiger");
    }

    public int getNumberOfStripes() {
        return numberOfStripes;
    }

    public int getSpeed() {
        return speed;
    }

    public String getSoundLevelOfRoar() {
        return soundLevelOfRoar;
    }

    public void setNumberOfStripes(int numberOfStripes) {
        this.numberOfStripes = numberOfStripes;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setSoundLevelOfRoar(String soundLevelOfRoar) {
        this.soundLevelOfRoar = soundLevelOfRoar;
    }

    @Override
    public void eatingCompleted() {
        System.out.println("Tiger: I have eaten meat.");
    }

    @Override
    public void walking(){
        System.out.println("Tiger: I am walking at the speed " + getSpeed() + " mph.");
    }

}
