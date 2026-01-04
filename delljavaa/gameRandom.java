package delljavaa;
import java.util.Scanner;
import java.util.Random;
public class gameRandom {
    public static void main (String[]args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 0 for Rock , 1 for Paper , 2 for Scissors");
        int userinput =sc.nextInt();

        Random random = new Random();
        int computerInput = random.nextInt(3);

        if (userinput == computerInput ){
            System.out.println("Draw");
        }
        else if(userinput==0 && computerInput==2 || userinput==1 && computerInput==0 ||userinput==2 &&computerInput==1){
            System.out.println("You Win ! ");
        }else{
            System.out.println("Computer Win !");
        }
      //  System.out.println("Computer Choise -->"+computerInput);
        if(computerInput==1){
            System.out.println("Computer Choise --> 1 - Paper");
        }
        if(computerInput==0){
            System.out.println("Computer Choise --> 0 - Rock");
        }
        if(computerInput==2){
            System.out.println("Computer Choise -->  2 - Scissors");
        }

    }
}
