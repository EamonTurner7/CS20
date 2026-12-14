/*

Program:RandomStats.java          Last Date of this Revision: December 14th 2026

Purpose: Create a RandomStats application that generates 500 random numbers between 0 and 9 and then displays the number of occurrences of each number
 

*/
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
/*
Random Number Statistics
0: 46 occurrences
1: 59 occurrences
2: 51 occurrences
3: 44 occurrences
4: 66 occurrences
5: 48 occurrences
6: 48 occurrences
7: 48 occurrences
8: 48 occurrences
9: 42 occurrences
*/
/*
0: 50 occurrences
1: 33 occurrences
2: 61 occurrences
3: 49 occurrences
4: 37 occurrences
5: 55 occurrences
6: 53 occurrences
7: 48 occurrences
8: 61 occurrences
9: 53 occurrences
*/