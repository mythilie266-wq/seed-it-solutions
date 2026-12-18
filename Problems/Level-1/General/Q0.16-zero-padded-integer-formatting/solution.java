/**
 * Problem: Q0.16 - Zero Padded Integer Formatting
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      if(sc.hasNextLong()){
        long a=sc.nextLong();
        long b=sc.nextLong();
        System.out.printf("%d%017d%n",a,b);
      }
      sc.close();
    }
}
