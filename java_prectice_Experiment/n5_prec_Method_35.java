package java_prectice_Experiment;
import java.util.Scanner;
public class n5_prec_Method_35 {
    Scanner sc = new Scanner(System.in);
    // q-1<><><>><<>><<><>>>>><><><><><><><><><><><><><><><><
   static void multiply(int n) {
        for (int i = 0; i < 10; i++) {
            System.out.format("%d X %d = %d\n", n, i, n * i);

        }
    }
  //  Quwstion -2 <<><><>><><>>>>>>>>><><><><><><><><>><><><><<>><<>><><<><><><><><><>
        static void pattern1(int n1){
            for (int i = 0; i < n1; i++) {
                for (int j = 0; j < i+1; j++) {
                    System.out.print("*");
                }
                System.out.println();

            }
        }
        //Queation -3 recurtion<><><><>><><><><<>,
    static void pattern_rec(int n){
       // pattern_rec(n-1);
        if(n>0){

            for(int i = n;i>0;i--) {
                for (int j = i ; j >0; j--) {

                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
// Question -3<><><><><><><>><><<>><<>><><><><><><><>><><><><><<><><><>><><><><><><><>><
        public static void main (String[]args) {
            Scanner sc = new Scanner(System.in);
              multiply(7);
            pattern1(5);
            //find avrage
          /*  System.out.println("Enter your Array Length");
           int  c= sc.nextInt();
            int [] a = new int [c];
            int sum=0;
            int l= a.length;
            int A;
            System.out.println("Enter the array numbers");

            for (int i = 0;i<a.length;i++){
                a[i]=sc.nextInt();

                sum =a[i]+sum;

            }

          //  for(int i = 0; i <a.length;i++){
            System.out.println(sum);
            A = sum/l;
            System.out.println("The sum of array number"+A);
            }


            }*/

            pattern_rec(5);


        }}



