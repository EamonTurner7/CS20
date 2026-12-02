package SkillBuilders;
import java.util.Scanner;

public class StudentRoster {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("How many students are in the class? ");
        int numberOfStudents = input.nextInt();
        input.nextLine();

        String[] students = new String[numberOfStudents];

        for (int i = 0; i < students.length; i++) {
            System.out.print("Enter student " + (i + 1) + "'s name: ");
            students[i] = input.nextLine();
        }

        System.out.println("\nStudent Roster");

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        input.close();
    }
}
