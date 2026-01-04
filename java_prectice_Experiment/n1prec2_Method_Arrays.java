package java_prectice_Experiment;

import java.util.Scanner;

public class n1prec2_Method_Arrays {
    public static int a(int a,int b){
        int z = a+b;
        System.out.println("Your Number Is :"+z);

        return 0;
    }


        public static void main(String[] args) {
int q= 23;
int w= 23;
          int c=  a(q,w);
            System.out.println(c);
            Scanner sc = new Scanner(System.in);
            int u = sc.nextInt();
            System.out.println("Your Number Is :"+u);
            System.out.println("Enter the Length of Array");
           int r = sc.nextInt();
            int [] m = new int[r];
            for (int i = 0; i<r;i++){
                m[i]= sc.nextInt();
            }
            for(int i=0;i<r;i++){
                System.out.print("Your array  "+i+"    Index IS :    "+m[i]);
            }
            float a = 7.875F;
            System.out.println(a);
            System.out.println("h");
            String g = sc.next();
            System.out.println("gyggu" + g);
            System.out.println("dffdddddddddddddddddddddddddddddf");
            System.out.println("nm mnnmmnm");
         /*   int [] m = new int[5];
            for(int i=1;i<m.length;i++){
            }*/
        }
    }

