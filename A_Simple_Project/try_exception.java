package A_Simple_Project;

import java.util.Scanner;
class    myrException extends Exception{
       public String toString(){
           return "i am a tooString Exception ";
       }
       public String getMessage(){
           return "i am a Message String (tooMessage)" ;
    }
}
public class try_exception {

    //finaly use
    public static int a(){
        try {
            int w =90;
            int e = 0;
            int s =w/e;
            return s;

        }catch (Exception e){
            System.out.println(e+"     finalay ");
        }
        return 0;
    }
    public static void main(String []args){
     /*   System.out.println("hello ");
        int aar[] = new int[5];
        aar[0]=11;
        aar[1]=22;
        aar[2]=33;
        aar[3]=44;
        aar[4]=55;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number 0to 4 your Number");
        int cs= sc.nextInt();
        try {
            System.out.println(aar[cs]);
        }catch(ArithmeticException e){
            System.out.println("k");

        } catch (ArrayIndexOutOfBoundsException eg){
           // eg.printStackTrace();
            System.out.println("ko");
        }catch (Exception e){
            System.out.println(" Exception ");
        }*/
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter your number");
        int a = sc.nextInt();
        if(a<90){
            try {
                throw new ArithmeticException("i am a ArthMetic exception");

            }catch (Exception e){
                System.out.println(e.getMessage());
                System.out.println(e.toString());
            }
        }
        System.out.println("out" );
       a();

    }
}
