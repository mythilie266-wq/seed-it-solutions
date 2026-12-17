/**
 * Problem: Q0.15 - Float to Integer Truncation
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-17
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      if(sc.hasNextFloat()){
      float val =sc.nextFloat();
      int result=(int)val;
      System.out.println(result);
     }
     sc.close();
    }
}
