package java_prectice_Experiment;
import java .util.Scanner;
import java.sql.SQLOutput;
import java.util.Arrays;

public class trainting {
    static int re(int z) {
        if (z == 1) {

            return 1;


        }
        return z + re(z - 1);

    }

    static void method(int n) {
        for (int i = n; i >= 1; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        System.out.println();
    }

    static int fib(int y) {
       /* if (y == 1) {
            return 1;
        }
        else if (y == 2) {
            return 1;
        }**/
  //y==0 return 0 is wromg because returm y-1= y=0 => 0-1=1
     //   if (y == 0) return 0;
        if (y == 1 || y == 2) return y - 1;

        else return fib(y - 1) + fib(y - 2);

    }

    public static void main(String[] arags) {
    //print star in print following in backword <><><>><><><><><<><>>>>>>>>>>>>>>>>>>>>>>>><>>>>>>>>>>>>>>>>>>>>>>>>><><><><><><><
        method(10);
 // the sum of natural number like 1+2+3+4+5+6+7+8+9+10+11<><>><><><><><><<>>><><><><><><>><<><><><><>><><><><><><><
        int j = re(11);
        System.out.println("The sum of First n natural Number" + j);
// Fibonacci Series 0,1,1,2,3,5,8,13,21 ><<><><><<><><>><><><><><><<>><<>><><<><><><>><><><><><><><><><><><><><><<<<<><><><><><><><><>><
        int k = fib(8);
        System.out.println("THE sum of " + k);


       Scanner sc = new Scanner(System.in);
//First way to find a minimum number in array (Taking user Input)<><><>><><><<><><><><><><><><><>><<><>><><><><><>><<><>
   /*  int b= sc.nextInt();
        int [] a = new int[6];
        int min;
        for(min = 0 ;min<a.length;min++){
            a[min]=sc.nextInt();
        }
        min = a[0];
        for(int i = 0 ;i<a.length;i++){
            if (a[i]<min){
                min=a[i];
            }

        }
        System.out.println(min);  */
// second way to fnd minimum number in array (Taking user input)<><><><><><><><><><><><><><><><><><>><<><><><><><>><><

      /*
       int[] q = new int[6];

        int min2;
        for (min2= 0; min2 < q.length; min2++) {
            q[min2] = sc.nextInt();
        }
        int c= q.length;
        for (int e : q) {
            if (e < c) {
                c = e;
            }
        }
        System.out.println(c);

       */
        // Find  minimum Array <><><><>><><><><><><<><>><<>><<>><<><><>><><><><><><><><><><><><><><><>><<><>><><><><
        /*
        System.out.println(" Minimum array on ar");
        int []ar= {1,2,3,4,5,6};
        int l = ar.length;
        for(int e:ar){
            if(e<l){
                l=e;
            }

        }
        System.out.println(l);
        */
        re(34);
    }
}
