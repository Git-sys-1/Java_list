package N25class;

import java.util.Scanner;

public class n36_Exeption_try {
    public static void main(String[] args) {
        int [] ar = new int[5];
        ar[0] = 23;
        ar[1]= 56;
        ar[2] = 12;
        ar[3]= 90;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter Your array Index");
        int ind = sc.nextInt();
        System.out.println("Enter Your NUmber You Want to Devide the value with");
        int number = sc.nextInt();
        try{
            System.out.println("the value at array Index entered Is :"+ar[ind]);
            System.out.println("the value of array divided Is :"+ar[ind]/number);
        }catch(ArithmeticException e){
            System.out.println(" ArithmeticException Some Exception occurred");
            System.out.println(e);
        }
        catch(ArrayIndexOutOfBoundsException w){
            System.out.println(" array ArithmeticException Some Exception occurred");
            System.out.println(w);
        }
        catch(Exception e){
            System.out.println("Some Exception occurred");
            System.out.println(e);
        }



    }
}
