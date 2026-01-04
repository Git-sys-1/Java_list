package java_prectice_Experiment;
import java.util.*;
public class game_guess_Number {
    public static void main(String[]args){
        int numberofguess=0;
        System.out.println("this is a class to use another class");
        n1prec2_Method_Arrays p = new n1prec2_Method_Arrays();
        Scanner sc = new Scanner(System.in);
        Random R = new Random();
        int computer = R.nextInt(100);
        int user = 0;
        boolean b= false;
        while(!b) {
            numberofguess++;
            System.out.println("please Enter The vAlue Under <=10");
             user = sc.nextInt();
             if(user<computer){
                 System.out.println("you enter smallest number");
             }
             if(user>computer){
                 System.out.println("you HAve Written big Number");
             }
            if (user == computer) {
                System.out.println("you are right that is : - "+computer+"\nyou total attempt "+numberofguess);
                break;
            }
        }
    }



    }

