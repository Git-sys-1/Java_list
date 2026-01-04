package javagroup;
import java.util.Scanner;
public class intro_taking_input {
    public static void main(String[]args){
        System.out.println("hello Java");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Name");
        String str = sc.next();
        System.out.println(str);
        System.out.println("Enter your first marks");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = a+b;
        System.out.println(sum);
        //Logical operator-
        System.out.println(67<5);
        System.out.println(56>6 && 54>6); //and operater
        System.out.println(56>6 || 54>6); //or operator
        System.out.println("hello");
    }
}
