/*

Program:Palindrome.java          Last Date of this Revision: December 14th 2026

Purpose: Create a Palindrome application that prompts the user for a string and then displays a message indicating whether or not the string is a palindrome
 

*/
package Mastery;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String word = input.nextLine();

        String reverse = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reverse += word.charAt(i);
        }

        if (word.equalsIgnoreCase(reverse)) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is not a palindrome.");
        }

        input.close();
    }
}
/*
Enter a string: tacocat
tacocat is a palindrome.
*/
/*
Enter a string: hello
hello is not a palindrome.
*/