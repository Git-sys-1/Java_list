package java_prectice_Experiment;

import java.util.Scanner;

public class n3prc5_25_Input_Arrays {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int d ;

        for (int i = 0; i <= 10; ++i) {
            System.out.printf("%d x %d = %d\n", n, i, n * i);
        }
        int[] a = new int[5];
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        for (int e : a) {
            System.out.println(e);
           // int sum = 0;

        //    d = sum + e;

          //  System.out.println(d);
        }


    }

    }