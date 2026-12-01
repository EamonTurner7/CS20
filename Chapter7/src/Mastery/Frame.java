/*

Program:Bowling.java          Last Date of this Revision: December 1st 2026

Purpose: Use object-Oriented development to create a Bowling application that simulates a simplified game of bowling
 

*/
package Mastery;



import java.util.Random;

public class Frame {
    private int throw1;
    private int throw2;
    private boolean strike;
    private boolean spare;

    public Frame() {
        Random rand = new Random();

        throw1 = rand.nextInt(11); 

        if (throw1 == 10) {
            strike = true;
            throw2 = 0;
        } else {
            throw2 = rand.nextInt(11 - throw1); 
            if (throw1 + throw2 == 10) {
                spare = true;
            }
        }
    }

    public int getScore() {
        if (strike) return 20;
        if (spare) return 15;
        return throw1 + throw2;
    }

    public String toString() {
        if (strike) return "Strike! (10)";
        if (spare) return "Spare! (" + throw1 + " + " + throw2 + ")";
        return throw1 + " + " + throw2;
    }
}
/*
Enter how many bowlers: 2
Enter the name for bowler 1: Eamon
Enter the name for bowler 2: Marcus

--- FRAME 1 ---
Eamon - Frame 1: 3 + 0
Score this frame: 3
Total score: 3
---------------------------
Marcus - Frame 1: 4 + 5
Score this frame: 9
Total score: 9
---------------------------

--- FRAME 2 ---
Eamon - Frame 2: 9 + 0
Score this frame: 9
Total score: 12
---------------------------
Marcus - Frame 2: 3 + 3
Score this frame: 6
Total score: 15
---------------------------

--- FRAME 3 ---
Eamon - Frame 3: 3 + 2
Score this frame: 5
Total score: 17
---------------------------
Marcus - Frame 3: 7 + 0
Score this frame: 7
Total score: 22
---------------------------

--- FRAME 4 ---
Eamon - Frame 4: Spare! (2 + 8)
Score this frame: 15
Total score: 32
---------------------------
Marcus - Frame 4: 1 + 7
Score this frame: 8
Total score: 30
---------------------------

--- FRAME 5 ---
Eamon - Frame 5: 4 + 3
Score this frame: 7
Total score: 39
---------------------------
Marcus - Frame 5: 1 + 3
Score this frame: 4
Total score: 34
---------------------------

---FINAL SCORES---
Eamon: 39
Marcus: 34

*/
/*
Enter how many bowlers: 3
Enter the name for bowler 1: joker
Enter the name for bowler 2: Batman
Enter the name for bowler 3: Robin

--- FRAME 1 ---
joker - Frame 1: Strike! (10)
Score this frame: 20
Total score: 20
---------------------------
Batman - Frame 1: 8 + 0
Score this frame: 8
Total score: 8
---------------------------
Robin - Frame 1: 1 + 0
Score this frame: 1
Total score: 1
---------------------------

--- FRAME 2 ---
joker - Frame 2: 2 + 1
Score this frame: 3
Total score: 23
---------------------------
Batman - Frame 2: 5 + 2
Score this frame: 7
Total score: 15
---------------------------
Robin - Frame 2: 2 + 1
Score this frame: 3
Total score: 4
---------------------------

--- FRAME 3 ---
joker - Frame 3: 4 + 5
Score this frame: 9
Total score: 32
---------------------------
Batman - Frame 3: 5 + 0
Score this frame: 5
Total score: 20
---------------------------
Robin - Frame 3: 2 + 4
Score this frame: 6
Total score: 10
---------------------------

--- FRAME 4 ---
joker - Frame 4: Spare! (5 + 5)
Score this frame: 15
Total score: 47
---------------------------
Batman - Frame 4: 2 + 2
Score this frame: 4
Total score: 24
---------------------------
Robin - Frame 4: Strike! (10)
Score this frame: 20
Total score: 30
---------------------------

--- FRAME 5 ---
joker - Frame 5: Strike! (10)
Score this frame: 20
Total score: 67
---------------------------
Batman - Frame 5: Spare! (9 + 1)
Score this frame: 15
Total score: 39
---------------------------
Robin - Frame 5: 0 + 0
Score this frame: 0
Total score: 30
---------------------------

---FINAL SCORES---
joker: 67
Batman: 39
Robin: 30
*/