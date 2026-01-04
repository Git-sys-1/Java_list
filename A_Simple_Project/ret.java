package A_Simple_Project;

import org.w3c.dom.ls.LSOutput;

import java.util.Random;
import java.util.Scanner;
class cl{
    Scanner scc = new Scanner(System.in);
    int i = scc.nextInt();
    int b = 100-i;
    String st = scc.nextLine();
    public void prin(){
        System.out.println(b);
        System.out.println(st);
    }

}
public class ret {
    static int z(int x,int y){
        if (x<=y){
            System.out.println(x*y);
        } else if (x>=y) {
            System.out.println(x+y);
        }
        return 1;
    }
    public static void main(String[] args) {
/*
        System.out.println("hello ");
        int a= 23;
        int b= 34;
        int c= z(a,b);


      //  System.out.println(c);
        Scanner sc = new Scanner(System.in);
        /*int s = sc.nextInt();
        for(int i = 1 ;i<=10;i++){
            System.out.println(s*i);}
            int w = sc.nextInt();
            if(w<=10){
                System.out.println("you");
            }else {
                System.out.println("not");
            }

        System.out.println("game ");
        int userInput = 0;
        Random random = new Random();
        int com = random.nextInt(20);
        System.out.println("please chose under 20");


        boolean bo = false;
        while (!bo) {
            int user = sc.nextInt();
            userInput ++;
            if (user == com) {
                System.out.println("you choise right");
                break;
            } else if (user < com) {
                System.out.println("You are chose small valuse");
            } else if (user > com) {
                System.out.println("please chose large number");
            }

        }
        System.out.println("you are chose in"+userInput);
*/
        Scanner sc = new Scanner(System.in);
       /* int sum = 0;
        int a = sc.nextInt();
        int [] mark = new int[a];
        for (int i = 0;i<mark.length;i++){
            mark[i]= sc.nextInt();
        }
        for(int i = 0;i<mark.length;i++){
            sum = sum+mark[i];
            System.out.println("sum of all"+mark[i]);
        }
        System.out.println(sum);
        for(int e:mark){
            System.out.println(e);
        }*/
        cl ni = new cl();

        ni.i = 450;
        ni.st="rr";
        ni.prin();

    }
}
