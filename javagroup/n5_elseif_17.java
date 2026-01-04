package javagroup;
import java.util.Scanner;
public class n5_elseif_17 {
    public static void main(String []args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        if(a>55) {
            System.out.println("you are semi experienced");
        }
        else if(a>45) {
            System.out.println(" you are experienced");

        }
        else if (a>25){
            System.out.println("you are Eligible ");
        }
        else
            System.out.println("Sorry You are' not eligible");

        /*switch (a){
            case 18:
            System.out.println("you are adult");
            break;
            case 23:
                System.out.println("you are eligible to get job");
                break;
             case 60:
                    System.out.println("you are going to retired");
                    break;
            default:

                System.out.println("Enjopoy your life");
                    }*/
        String v = sc.next();
        switch(v){
        case "gfkkf" :{
                System.out.println("right");
                break;}
            case "gg":
                System.out.println("bye");
                break;
            default:
                System.out.println("hrrrrrlrllrlr");
        }
    }


        }




