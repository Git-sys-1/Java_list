package javagroup;
import java.util.Scanner;
public class n13_Method_31 {
    static int logic (int x,int y){
        int z;
        if (x>y){
            z= x+y;
        }
        else{
            z= (x*y)*5;
        }
        System.out.println(z);
        return z;
    }
    public static void main(String[] args){


        int a = 7 ;
        int b= 8;
        // use fore object when static is deleted
    //    n13_Method_31 obj = new n13_Method_31();
      //  int c = obj.logic(a,b) ;
    //    System.out.println(c);
        int c;
       if (a>b){
           c= a+b;
       }
        else{
           c= (a*b)*5;
        }
       System.out.println(c);
        int a1 = 67;
        int b1 = 23;
        int c1 = logic(a1,b1);
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(str);


    }
}
