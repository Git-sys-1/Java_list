package javagroup;

import java.util.Scanner;

public class n16_Recurtion_36 {
    static long factorial(long n) {
        if (n == 0 || n == 1) {
            return 1;

        } else {
            return n * factorial(n - 1);
        }
    }
     static long factorial_Iterative(long h) {
            if (h==0||h==1){
                return  1;

            }
            else{
                long product = 1;
                for (long i = 1 ;i<=h;i++){
                    product *=i;

                }
                return product;

            }


        }
    public static void main (String [] args ){
        System.out.println( factorial_Iterative(5));
        System.out.println("Enter your factorial Number");
        Scanner sc = new Scanner(System.in);
        System.out.println(factorial_Iterative(sc.nextLong()));
        System.out.println(   factorial(3));





        }
    }


