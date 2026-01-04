package N25class;

import java.util.Scanner;

public class n54_just_return {
    public static void main(String[]args){
        System.out.println("Hello");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println(a);
        int b=  sc.nextInt();
        int [] ar = new int[b];
        for(int i=0;i<ar.length;i++){
            System.out.println(ar[i]);

            System.out.println(i);

            for (int e :ar){
                System.out.println(e);

            }
        }

    }
}
