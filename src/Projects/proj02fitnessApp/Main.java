package Projects.proj02fitnessApp;

public class Main {
    public static void main(String[] args) {
        BMICalculator bmiCalculator = new BMICalculator();

        double weightInPounds = 154;
        double heightInInches = 70;
        double bmiImperial = bmiCalculator.doublecalculateBmiImperial(weightInPounds, heightInInches);

        double weightInKilos = 70;
        double heightInMeters = 1.82;
        double bmiMetric = bmiCalculator.calculateBmiMetric(weightInKilos, heightInMeters);

        System.out.println("BMI in Imperial System: " + bmiImperial);
        System.out.println("BMI in Metric System: " + bmiMetric);

    }
}
