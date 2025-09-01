package Projects.proj02fitnessApp;

public class BMICalculator {
    public double doublecalculateBmiImperial(double weightInPounds, double heighInInches){
        return weightInPounds / (heighInInches * heighInInches) * 703;
    }

    public double calculateBmiMetric(double weightInKilos, double heightInMeters){
        return weightInKilos / (heightInMeters* heightInMeters);
    }
}
