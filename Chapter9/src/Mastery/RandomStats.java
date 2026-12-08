package Mastery;

public class RandomStats {
    public static void main(String[] args) {

        int[] numbers = new int[10];

        for (int i = 0; i < 500; i++) {
            int randomNumber = (int)(Math.random() * 10);
            numbers[randomNumber]++;
        }

        System.out.println("Random Number Statistics");

        for (int i = 0; i < numbers.length; i++) {
            System.out.println(i + ": " + numbers[i] + " occurrences");
        }
    }
}
