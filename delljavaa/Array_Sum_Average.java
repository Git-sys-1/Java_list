package delljavaa;
import java.util.Scanner;
public class Array_Sum_Average {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Array Length");
        int b = sc.nextInt();
        int[] a = new int[b];
        int sum = 0;
        for (int i = 0; i < a.length; i++) {

            a[i] = sc.nextInt();
            sum = sum + a[i];
            //  System.out.println(a[i]);

        }
        System.out.println("The Sum of Number");
        System.out.println(sum);
        System.out.println("YOur Input Number");
        for (int e : a) {
            System.out.println(e);
        }
        System.out.println("Average of Number");
        int d = sum / a.length;
        System.out.println(d);
    }//   System.out.println(e);
    }

