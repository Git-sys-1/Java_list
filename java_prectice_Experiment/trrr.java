package java_prectice_Experiment;
import java.util.Scanner;
public class trrr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    /*    int a = 1;
        for (int j = a; j < 5; j++) {


      //      System.out.println("Enter" + j + "st");
            String[] g = new String[5];

            for (int i = 0; i < 5; i++) {

                g[i] = sc.nextLine();


            }
            System.out.println("Enter" + j + "st");

            for (int i = 0; i < 5; i++) {

                System.out.println(i + g[i]);

            }
        }*/
        // taking user Input and Adding two Number
        System.out.println("Enter your Array Length");
        int c = sc.nextInt();
        int[] a = new int[c];
        int sum = 0;
        int l = a.length;
        int A;
        System.out.println("Enter the array numbers");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
            sum = sum + a[i];


        }
        System.out.println(sum);

        for (int e : a) {
            System.out.println(e);
        }
    }
}

