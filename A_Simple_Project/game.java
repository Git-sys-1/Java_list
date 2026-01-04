package A_Simple_Project;

import java.util.Random;
import java.util.Scanner;

public class game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("0-rock , 1-paper , 2-scissor");
        int ui = sc.nextInt();
        Random random = new Random();
        int com = random.nextInt(2);
        if(ui>=3){
            System.out.println("invalid");
        }
       else if (ui == com) {
            System.out.println("draw");
        } else if (ui==0&& com==1||ui==1&&com==2||ui==2&&com==0) {
            System.out.println("you lose");
        } else {
            System.out.println("you win");
        }
        System.out.println("computer coise"+com);


    }
}
