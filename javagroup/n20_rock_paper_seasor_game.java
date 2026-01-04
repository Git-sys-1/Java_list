package javagroup;

import java.util.Random;
import java.util.Scanner;

public class n20_rock_paper_seasor_game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("0-Rock: 1 -Paper; 2- Scissor");
        int ui = sc.nextInt();
        Random random = new Random();
        int ci = random.nextInt(3);
        if (ui <= 2) {
            System.out.println("valid");
            if (ui == ci) {
                System.out.println("Draw");
            } else if (ui == 0 && ci == 2 || ui == 1 && ci == 0 || ui == 2 && ci == 1) {
                System.out.println("you win");
            } else {
                System.out.println("Computer wins");
            }
            System.out.println("Computer Choise-" + ci);
        }
else {
            System.out.println("wrong Choise");
        }
    }
}