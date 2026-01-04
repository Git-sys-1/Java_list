package delljavaa;
import java.util.Scanner;

public class returnn {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("hello");
        int a = 1;
        int b = 23;
        int c = a+b;
        System.out.println(c);
        System.out.printf( "%d+%d = %d",b,a,c);
        for(int i=10;i>=1;i--){
            System.out.println(i);

        }
        int bb = sc.nextInt();
int [] aa = new int[bb];
for(int i = 0;i<aa.length;i++){
    aa[i]=sc.nextInt();
}
for(int i = 0;i<aa.length;i++){
    System.out.println(aa[i]);
}
//for(int i= aa.length;i>0;i--){
   // System.out.println([aa]i);
}

    }
   // }
