/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vu.lotteryprogram;
import java.util.Random;
import java.util.Scanner;

public class LotteryProgram {
    public static void main(String[] args) {
        String lottery = generateLotteryNumber();
        System.out.println("Lottery number is: " + lottery); 

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your 3-digit guess: ");
        String guess = scanner.next();

        checkGuess(lottery, guess);

        scanner.close();
    }

    public static String generateLotteryNumber() {
        Random rand = new Random();
       
        return String.format("%03d", rand.nextInt(1000));
    }

    public static void checkGuess(String lottery, String guess) {
        if (lottery.equals(guess)) {
            System.out.println("Exact match! You win big!");
        } else if (hasDigits(lottery, guess)) {
            System.out.println("You matched some digits!");
        } else {
            System.out.println("No match.");
        }
    }

    public static boolean hasDigits(String lottery, String guess) {
        for (char c : guess.toCharArray()) {
            if (lottery.indexOf(c) != -1) {
                return true; 
            }
        }
        return false;
    }
}
      

