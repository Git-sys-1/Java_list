package javagroup;
import java.sql.SQLOutput;
import java.util.Scanner;
public class n15_varArgs_33 {
    static int sum(int a, int b) {
        return a + b;
    }

    ///Scanner sc =  new Scanner(System.in);
    // int a = sc.nextInt();
    static int sum( int... arr) {

        //avalabe4 int as [] sum use as method
        int Result = 0;
        for (int e : arr) {
            Result += e;

        }
        return Result;

    }

    public static void main(String[] args) {
        int summ=0;
       // System.out.println(sum(12+221+12+12+2+12+12+1+2+12+1+21+212+12+1+2+1+2+12+2));

        Scanner sc = new Scanner(System.in);
  /*      System.out.println("Enter your  Number Length ");
        int a = sc.nextInt();
        int[] Number = new int[a];
        System.out.println("Enter your output");
        for (int i = 0; i < a; i++) {
            Number[i] = sc.nextInt();

        }

        for (int i = 0; i < a; i++) {
            System.out.print("your output is   ::  ");
            System.out.println("Sum of Variables" + sum(Number));
        }*/
        //int a =sc.nextInt();

       //  System.out.println(sum(23 + 23 + 23 + 23 + 32 + 23));
        // avalabe4 int as [] sum use as method
        // Number[i]  = i+Number[i] ;
        // Number[i]= sum(i);


        System.out.println("limit");
        int limit = sc.nextInt();
        int  a = sc.nextInt();
        int [] j = new int[a];
        System.out.println(j);
        int c =  sc.nextInt();
        //   for (int i = a; i < j.length; i++) {

        //   System.out.println(sum(1));

    }
}

