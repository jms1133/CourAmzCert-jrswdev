package Projects.proj01superHeroes;

public class Main {
    public static int calculatePunchDamage(int strength) {
        return strength * 2;
    }

    public static int calculateSpecialAttackDamage(int strength, String attackType){
        return strength;
    }

    public static void main(String[] args) {
        int villainHealth = 100;
        int punchStrength = 20;

        int remainingHealth = villainHealth - calculatePunchDamage(punchStrength);

        System.out.println("Villain's remaining health: " + remainingHealth);
    }
}
